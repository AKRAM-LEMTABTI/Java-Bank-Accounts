package Compte;

public class CompteEpargne extends Compte {

    private double tauxInteret;

    public CompteEpargne(String numero, double soldeInitial, double tauxInteret) {
        super(numero, soldeInitial);
        this.tauxInteret = tauxInteret;
    }

    @Override
    public boolean retirer(double montant) {
        if (montant > 0 && (solde - montant) >= 0) {
            solde -= montant;
            System.out.println(montant + "€ retirés du compte épargne " + numero);
            return true;
        } else {
            System.out.println("Retrait impossible pour le compte épargne " + numero);
            return false;
        }
    }

    public double getTauxInteret() {
        return tauxInteret;
    }

    public void setTauxInteret(double tauxInteret) {
        this.tauxInteret = tauxInteret;
    }
}
