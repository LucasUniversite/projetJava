package prestation;

public class PrestationSale extends Prestation {

    public PrestationSale(String categorieVehicule) {
        super(categorieVehicule);
    }

    public double prelavage() {
        return 5 * coef();
    }

    public double nettoyage() {
        return prelavage() + lavage() + sechage() + interieur();
    }

    @Override
    public String toString() {
        return "Prestation sale categorie " + getCategorieVehicule();
    }
}
