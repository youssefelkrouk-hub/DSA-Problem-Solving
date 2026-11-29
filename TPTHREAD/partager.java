package TPTHREAD;

public class partager implements Runnable{
    private Exo3_Comptebancaire compte;
    public partager(Exo3_Comptebancaire compte){
        this.compte = compte;
    }
    @Override
    public void run(){
        while(true){
            demanderRetrait(200);
            if(compte.getSolde() < 200){
                System.out.println("Le compte est à découvert");
                break;
            }
            else{
                System.out.println("Pas assez d'argent pour " + Thread.currentThread().getName());  

            }
            try{
                Thread.sleep(1000);
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }  

        }
        public synchronized void demanderRetrait(double montant){
            // synchronized(this.compte){
            if(this.compte.getSolde() >= montant){
                System.out.println(Thread.currentThread().getName() + " a retiré " + montant);
                this.compte.retirer(montant);
            }
            else{
                System.out.println("Pas assez d'argent pour " + Thread.currentThread().getName());
            }
    }
}
    


