package ch.mondher;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public abstract class Compte {

    protected String iban;
    protected double solde;
    protected LocalDate dateOuverture;
    protected double transaction;

    public Compte(String iban, double solde, LocalDate dateOuverture) {
        this.iban = iban;
        this.solde = solde;
        this.dateOuverture = dateOuverture;
        //this.transaction = transaction;
    }

    public void deposer(double montant) {
        solde += montant;
    }

    public void consulter() {
        System.out.println("Votre est de : " + solde);
    }
}
