package ch.mondher;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        CompteCourant cc = new CompteCourant("FR5555", 1000000.000, LocalDate.now(), 1000.00, false);
        CompteEpargne ce = new CompteEpargne("Fr111",100,LocalDate.now(),2);
        PlanEpargneLogement pel = new PlanEpargneLogement("FR222",50000,LocalDate.now());
        /*
        System.out.println(cc.iban + cc.solde + cc.dateOuverture+cc.getDecouvert()+cc.getBloque());
        cc.retirer(100);
        System.out.println(cc.solde);
        cc.deposer(200);
        System.out.println(cc.solde);
        cc.envoyerArgentPEL(300,20);
        cc.consulter();
        */
        /*
        System.out.println(ce.iban + ce.solde + ce.dateOuverture + ce.getTaux());
        ce.deposer(500);
        System.out.println(ce.solde);
        ce.retirer(150);
        ce.consulter();
        */
        /*
        System.out.println(pel.iban +pel.solde +pel.dateOuverture);
        pel.deposer(1000);
        System.out.println(pel.solde);
        pel.consulter();
        pel.fermerPEL(cc);
        cc.consulter();
        */
        Client client1 = new Client(22,"toto","tata","metz");
        /*
        client1.ouvrirCompte(TypeCompte.COURANT);
        System.out.println(client1.getAdresse()+client1.getPrenom()+client1.getNom()+client1.getNumClient());
        */


    }
}