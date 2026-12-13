package prestation;

public class PrestationSale extends Prestation {

    public PrestationSale(String categorieVehicule) {
        super(categorieVehicule);
    }

    @Override
    public String toString() {
        return "Prestation sale categorie " + getCategorieVehicule();
    }
}
