package prestation;

public class Prestation {
    private String categorieVehicule;

    public Prestation(String categorieVehicule) {
        this.categorieVehicule = categorieVehicule;
    }

    protected double coef() {
        if ("B".equals(categorieVehicule)) return 1.5;
        if ("C".equals(categorieVehicule)) return 1.75;
        return 1;
    }

    public double lavage() {
        return 20 * coef();
    }

    public double sechage() {
        if ("B".equals(categorieVehicule)) return 10.5;
        if ("C".equals(categorieVehicule)) return 11;
        return 10;
    }

    protected double interieur() {
        if ("C".equals(categorieVehicule)) return 40;
        return 30;
    }

    public String getCategorieVehicule() {
        return categorieVehicule;
    }

    public double nettoyage() {
        return lavage() + sechage();
    }

    // Prix sans decimale inutile : 60 au lieu de 60.0, mais 94.75 reste 94.75
    protected String prixVersFichier() {
        double prix = nettoyage();
        if (prix == (int) prix) return "" + (int) prix;
        return "" + prix;
    }

    public String versFichier() {
        return categorieVehicule + " : " + prixVersFichier();
    }

    public String toString() {
        return "Prestation categorie " + categorieVehicule;
    }
}