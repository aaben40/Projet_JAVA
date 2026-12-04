public class PrestationSale extends Prestation {
    public PrestationSale(char categorie) {
        super(categorie);
    }

    @Override
    public double nettoyage() {
        return prelavage() + lavage() + sechage() + nettoyageInterieur();
    }

    @Override
    public String toString() {
        return "PrestationSale{categorie=" + getCategorie() + "}";
    }
}
