package ch.mondher;

import java.time.LocalDate;

public class PlanEpargneLogement extends Compte {

    public PlanEpargneLogement(String iban, double solde, LocalDate dateOuverture) {
        super(iban, solde, dateOuverture);
    }

    public void fermerPEL(CompteCourant cc) {
        cc.solde += solde;
    }
}
