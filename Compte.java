package Compte;

public abstract class Compte {

    protected String numero;
    protected double solde;

    public Compte(String numero, double soldeInitial) {
        this.numero = numero;
        this.solde = soldeInitial;
    }

    
    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
            System.out.println(montant + "€ déposés sur le compte " + numero);
        } else {
            System.out.println("Montant invalide !");
        }
    }

    public abstract boolean retirer(double montant);

    public void afficherSolde() {
        System.out.println("Solde du compte " + numero + " : " + solde + "€");
    }
}

