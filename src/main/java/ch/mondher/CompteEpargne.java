package ch.mondher;

import java.time.LocalDate;
import java.util.Date;

public class CompteEpargne extends Compte implements IRetirer {

    private float taux;

    public CompteEpargne(String iban, double solde, LocalDate dateOuverture, float taux) {
        super(iban, solde, dateOuverture);
        this.taux = taux;
    }

    public float getTaux(){ return taux;}

    @Override
    public void retirer(double transaction) {
        if (solde <= 0 || (solde - transaction <= 0)) {
            System.out.print("Solde inssufisant !");
        }
        else {
            solde -= transaction;
        }
    }
}
