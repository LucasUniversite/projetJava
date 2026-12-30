package prestation;

public class PrestationExpress extends Prestation {
    private boolean nettoyerInterieur;


    public PrestationExpress(String categorieVehicule, boolean nettoyerInterieur) {
        super(categorieVehicule);
        this.nettoyerInterieur = nettoyerInterieur;
    }

    public double nettoyage() {
        double prix = super.nettoyage();
        if (nettoyerInterieur) prix += interieur();
        return prix;
    }

    @Override
    public String versFichier() {
        return getCategorieVehicule() + " : " + nettoyerInterieur + " : " + prixVersFichier();
    }

    @Override
    public String toString() {
        return "Prestation express categorie " + getCategorieVehicule() + " ; Nettoyer interieur : " + nettoyerInterieur;
    }
}