package prestation;

public class Prestation {
    private String categorieVehicule;

    public Prestation(String categorieVehicule) {
        this.categorieVehicule = categorieVehicule;
    }

    public String getCategorieVehicule() {
        return categorieVehicule;
    }

    public String toString() {
        return "Prestation categorie " + categorieVehicule;
    }
}