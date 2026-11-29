package TPTHREAD;

public class Exo3_Comptebancaire {
    private double solde;

    public Exo3_Comptebancaire(double solde) {
        this.solde = solde;
    }

    public double getSolde(){
        return solde;
    }
    public void setSolde(double solde){
        this.solde = solde;
    }
    public void retirer(double montant){
        this.solde -= montant;
    }

}
