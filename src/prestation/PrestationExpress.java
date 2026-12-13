package prestation;

public class PrestationExpress extends Prestation {
    private boolean nettoyerInterieur;


    public PrestationExpress(String categorieVehicule, boolean nettoyerInterieur) {
        super(categorieVehicule);
        this.nettoyerInterieur = nettoyerInterieur;
    }

    @Override
    public String toString() {
        return "Prestation express categorie " + getCategorieVehicule() + " ; Nettoyer interieur : " + nettoyerInterieur;
    }
}