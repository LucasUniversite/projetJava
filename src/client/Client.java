package client;

public class Client {

    private int numClient;
    private String nom;
    private String telephone;
    private String adresse;

    public Client(int numClient, String nom, String telephone) {
        this.numClient = numClient;
        this.nom = nom;
        this.telephone = telephone;
    }

    public Client(int numClient, String nom, String telephone, String adresse) {
        this(numClient, nom, telephone);
        this.adresse = adresse;
    }

    public String toString() {
        return "Client " + numClient + " : " + nom + " (" + telephone + (adresse != null ? " ; " + adresse : "") +  ")";
    }



    public String versFichier() {
        return numClient + " : " + nom + " : " + telephone + (adresse != null ? " : " + adresse : "");
    }

  public int getNumClient() {
    return numClient;
    }

  public String getNom() {
    return nom;
    }

  public String getTelephone() {
    return telephone;
    }



    public boolean placerApres(Client autre) {
    return this.nom.compareToIgnoreCase(autre.nom) > 0;
}






}
