package prestation;

public class PrestationTresSale extends PrestationSale {
    private int typeSalissure;

    public PrestationTresSale(String categorieVehicule, int typeSalissure) {
        super(categorieVehicule);
        this.typeSalissure = typeSalissure;
    }

    @Override
    public String toString() {
        return "Prestation tres sale categorie " + getCategorieVehicule() + " ; Type de salissure " + typeSalissure;
    }
}
