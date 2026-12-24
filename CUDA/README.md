# Converting Vector Addition to CUDA

This lab converts a C program computing `out[i] = a[i] + b[i]` (10,000,000 elements) into a CUDA program that runs the computation on a GPU.

## What is CUDA?

CUDA is NVIDIA's platform and programming model for general-purpose computing on GPUs. It extends C/C++.

- **Host:** the CPU and its memory.
- **Device:** the GPU and its memory.
- **Kernel:** a function marked `__global__` that runs on the GPU.
- **Thread, block, grid:** threads are grouped into blocks, and blocks form a grid. Each thread finds its element with `i = blockIdx.x * blockDim.x + threadIdx.x`.

## Why compute on a GPU instead of a CPU?

A CPU has a few powerful cores, suited to sequential and complex logic. A GPU has many simpler cores, suited to applying the same operation to lots of data in parallel. Vector addition fits well because each element is independent.

A GPU is not always faster: data transfers and kernel launches take time.

## Files and commands

`vector_add.cu` is the CUDA source file, containing both host and device code. It needs an NVIDIA GPU (in Google Colab, select a GPU runtime).

```bash
nvcc -O2 vector_add.cu -o vector_add_gpu
./vector_add_gpu          # 10,000,000 elements
./vector_add_gpu 1000     # 1,000 elements
```

In a Colab cell, put `!` before each command.

## Answers to the TP questions

1. **Copy the file:** `vector_add.c` was copied to `vector_add.cu`.
2. **GPU kernel:** `vector_add()` became a `__global__` function. The loop was replaced by one thread per element, with an `if (i < n)` boundary check.
3. **Kernel call:** `vector_add<<<blocks, threads>>>(...)`, with 256 threads per block.
4. **Compile and run:** the first version compiled but failed at run time.
5. **What do you notice?** "An illegal memory access was encountered": the kernel received pointers to host memory, which the GPU could not access.
6. **Device memory:** allocated with `cudaMalloc()` and released with `cudaFree()`.
7. **Transfers:** `a` and `b` are copied host to device, and `out` device to host, with `cudaMemcpy()`.
8. **Performance:** see below. The program passes its verification.

## Results (Tesla T4, CUDA 13.0, average of 10 runs)

| N | CPU (ms) | GPU kernel (ms) | GPU with transfers (ms) | Kernel speedup | Total speedup |
|---|---|---|---|---|---|
| 10,000,000 | 10.051 | 0.456 | 26.465 | 22.04 | 0.38 |
| 1,000 | 0.001 | 0.011 | 0.050 | 0.06 | 0.01 |

Speedup = CPU time / GPU time. Allocation time is not included. The times for N = 1,000 are very small, so those ratios are only approximate.

## Conclusion

For 10,000,000 elements, the kernel is about 22 times faster than the CPU, but transfers take about 98% of the GPU time, making the GPU slower overall. GPUs are most useful when there is a lot of computation per transferred element, or when data stays on the GPU for several operations.
