/*
 * Auteurs : Adam Ben Amar, Ismaël Gahlouzi, Youssouf Gaye et Othman Errafyqy - BDML 2
 */
package stationLavage;

public class PrestationTresSale extends PrestationSale {

    private int typeSalissure;

    public PrestationTresSale(char categorie, int typeSalissure) {
        super(categorie);
        this.typeSalissure = typeSalissure;
    }

    public int getTypeSalissure() {
        return typeSalissure;
    }

    public double surcout() {
        double montant;
        switch (typeSalissure) {
            case 1:
                montant = 4;
                break;
            case 2:
                montant = 6;
                break;
            case 3:
                montant = 5;
                break;
            case 4:
                montant = 8;
                break;
            default:
                montant = 0;
                break;
        }
        return montant;
    }

    @Override
    public double lavage() {
        return super.lavage() + surcout();
    }

    @Override
    public double prelavage() {
        return super.prelavage() + surcout();
    }

    @Override
    public String toString() {
        return "Prestation véhicule très sale, catégorie " + getCategorie() + ", salissure n°" + typeSalissure
                + ", prix : " + nettoyage() + " €";
    }
}
