package prestation;

public class PrestationTresSale extends PrestationSale {
    private int typeSalissure;

    public PrestationTresSale(String categorieVehicule, int typeSalissure) {
        super(categorieVehicule);
        this.typeSalissure = typeSalissure;
    }

    private double surcout() {
        if (typeSalissure == 1) return 3;
        if (typeSalissure == 2) return 4;
        if (typeSalissure == 3) return 5;
        return 6;
    }

    public double prelavage() {
        return super.prelavage() + surcout();
    }

    public double lavage() {
        return super.lavage() + surcout();
    }

    @Override
    public String versFichier() {
        return getCategorieVehicule() + " : " + typeSalissure + " : " + prixVersFichier();
    }

    @Override
    public String toString() {
        return "Prestation tres sale categorie " + getCategorieVehicule() + " ; Type de salissure " + typeSalissure;
    }
}
