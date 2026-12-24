#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <math.h>
#include <assert.h>
#include <chrono>

#define N 10000000
#define MAX_ERR 1e-6
#define RUNS 10
// Stop with a clear message if a CUDA call fails
#define CHECK(call) do { cudaError_t e = (call); if (e != cudaSuccess) { \
    printf("CUDA error line %d: %s\n", __LINE__, cudaGetErrorString(e)); exit(1); } } while (0)

void vector_add_cpu(float *out, float *a, float *b, int n) {
    for (int i = 0; i < n; i++) out[i] = a[i] + b[i];
}

__global__ void vector_add(float *out, float *a, float *b, int n) {
    int i = blockIdx.x * blockDim.x + threadIdx.x;
    if (i < n) out[i] = a[i] + b[i];
}

int main(int argc, char **argv) {
    int n = (argc > 1) ? atoi(argv[1]) : N;
    size_t bytes = sizeof(float) * n;

    // Host memory
    float *a = (float *)malloc(bytes), *b = (float *)malloc(bytes);
    float *out = (float *)malloc(bytes), *out_cpu = (float *)malloc(bytes);
    for (int i = 0; i < n; i++) { a[i] = 1.0f; b[i] = 2.0f; }
    memset(out, 0, bytes); memset(out_cpu, 0, bytes);

    // Q6: allocate device memory
    float *d_a, *d_b, *d_out;
    CHECK(cudaMalloc(&d_a, bytes));
    CHECK(cudaMalloc(&d_b, bytes));
    CHECK(cudaMalloc(&d_out, bytes));

    int threads = 256;
    int blocks = (n + threads - 1) / threads;

    cudaEvent_t t0, t1, t2, t3;
    CHECK(cudaEventCreate(&t0)); CHECK(cudaEventCreate(&t1));
    CHECK(cudaEventCreate(&t2)); CHECK(cudaEventCreate(&t3));

    // Warm-up, not measured
    vector_add<<<blocks, threads>>>(d_out, d_a, d_b, n);
    CHECK(cudaDeviceSynchronize());

    double cpu = 0, h2d = 0, kernel = 0, d2h = 0;
    for (int r = 0; r < RUNS; r++) {
        auto s = std::chrono::steady_clock::now();
        vector_add_cpu(out_cpu, a, b, n);
        auto e = std::chrono::steady_clock::now();
        cpu += std::chrono::duration<double, std::milli>(e - s).count();

        // Q7: transfers, kernel, transfer back
        CHECK(cudaEventRecord(t0));
        CHECK(cudaMemcpy(d_a, a, bytes, cudaMemcpyHostToDevice));
        CHECK(cudaMemcpy(d_b, b, bytes, cudaMemcpyHostToDevice));
        CHECK(cudaEventRecord(t1));
        vector_add<<<blocks, threads>>>(d_out, d_a, d_b, n);
        CHECK(cudaGetLastError());
        CHECK(cudaEventRecord(t2));
        CHECK(cudaMemcpy(out, d_out, bytes, cudaMemcpyDeviceToHost));
        CHECK(cudaEventRecord(t3));
        CHECK(cudaEventSynchronize(t3));

        float ms;
        CHECK(cudaEventElapsedTime(&ms, t0, t1)); h2d += ms;
        CHECK(cudaEventElapsedTime(&ms, t1, t2)); kernel += ms;
        CHECK(cudaEventElapsedTime(&ms, t2, t3)); d2h += ms;
    }
    cpu /= RUNS; h2d /= RUNS; kernel /= RUNS; d2h /= RUNS;
    double total = h2d + kernel + d2h;

    for (int i = 0; i < n; i++) {
        assert(fabs(out[i] - a[i] - b[i]) < MAX_ERR);
        assert(fabs(out_cpu[i] - out[i]) < MAX_ERR);
    }
    printf("N = %d\nout[0] = %f\nPASSED\n", n, out[0]);
    printf("CPU: %.3f ms\nH2D: %.3f ms\nKernel: %.3f ms\nD2H: %.3f ms\n", cpu, h2d, kernel, d2h);
    printf("GPU end-to-end: %.3f ms\n", total);
    printf("Speedup (kernel): %.2f\nSpeedup (end-to-end): %.2f\n", cpu / kernel, cpu / total);

    // Q6: free device memory
    CHECK(cudaFree(d_a)); CHECK(cudaFree(d_b)); CHECK(cudaFree(d_out));
    cudaEventDestroy(t0); cudaEventDestroy(t1); cudaEventDestroy(t2); cudaEventDestroy(t3);
    free(a); free(b); free(out); free(out_cpu);
    return 0;
}
