package ch.mondher;

import java.time.LocalDate;
import java.util.Date;

public class CompteCourant extends Compte implements IRetirer {

    private double decouvert;
    //private  double montantVirPEL;
    //private int jourVirPEL;
    private boolean bloque;


    public CompteCourant(String iban, double solde, LocalDate dateOuverture, double decouvert, boolean bloque) {
        super(iban, solde, dateOuverture);
        this.decouvert = decouvert;
        //this.montantVirPEL = montantVirPEL;
        //this.jourVirPEL = jourVirPEL;
        this.bloque = bloque;
    }

    public double getDecouvert() { return decouvert;}

    public boolean getBloque() {return bloque;}

    public String getIBAN() { return iban;}

    public boolean verifierStatutCC() {
        bloque = false;
        if (solde < decouvert) {
            bloque = true;
            System.out.println("Votre compte est bloqué !");
            return bloque;
        }
        else if (bloque && ((solde - transaction) < this.decouvert)) {
            bloque = true;
            System.out.print("Solde inssufisant !");
            return bloque;
        }
        return bloque;
    }

    public double envoyerArgentPEL(double montantVirPEL, int jourVirPEL) {
        LocalDate today = LocalDate.now();
        int jour = today.getDayOfMonth();
        if (jour == jourVirPEL) {
            boolean status = verifierStatutCC();
            transaction = montantVirPEL;
            if (!status) {
                solde -= transaction;
            }
        }
        return solde;
    }

    @Override
    public void retirer(double transaction) {
        boolean status = verifierStatutCC();
        if (!status) {
            solde -= transaction;
        }
    }
}
