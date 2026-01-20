package ch.mondher;

import java.util.List;

public class Client {
    private int numClient;
    private String nom ;
    private String prenom;
    private String adresse;
    private List<Compte> listeCompte;

    public Client(int numClient, String nom,String prenom, String adresse){
        this.numClient = numClient;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
    }

    public int getNumClient(){ return numClient;}
    public String getNom() {return nom;}
    public String getPrenom() {return prenom;}
    public String getAdresse() {return adresse;}


    public void ouvrirCompte(TypeCompte type) {

        switch (type) {
            case COURANT:
                System.out.println("Ouverture d'un compte courant");
                break;

            case EPARGNE:
                System.out.println("Ouverture d'un compte épargne");
                break;

            case PEL:
                System.out.println("Ouverture d'un compte PEL");
                break;

            default:
                throw new IllegalArgumentException("Type de compte inconnu : " + type);
        }
    }



}
