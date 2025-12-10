package Compte;

public class CompteCourant extends Compte {

    private double decouvertAutorise;

    public CompteCourant(String numero, double soldeInitial, double decouvertAutorise) {
        super(numero, soldeInitial);
        this.decouvertAutorise = decouvertAutorise;
    }

    @Override
    public boolean retirer(double montant) {
        if (montant > 0 && (solde - montant) >= -decouvertAutorise) {
            solde -= montant;
            System.out.println(montant + "€ retirés du compte courant " + numero);
            return true;
        } else {
            System.out.println("Retrait impossible pour le compte courant " + numero);
            return false;
        }
    }

    public double getDecouvertAutorise() {
        return decouvertAutorise;
    }

    public void setDecouvertAutorise(double decouvertAutorise) {
        this.decouvertAutorise = decouvertAutorise;
    }
}

