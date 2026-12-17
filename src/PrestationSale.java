/*
 * Auteurs : Adam Ben Amar, Ismaël Gahlouzi, Youssouf Gaye et Othman Errafyqy - BDML 2
 */
package stationLavage;

public class PrestationSale extends Prestation {

    public PrestationSale(char categorie) {
        super(categorie);
    }

    @Override
    public double nettoyage() {
        return prelavage() + super.nettoyage() + prixInterieur();
    }

    @Override
    public String toString() {
        return "Prestation véhicule sale, catégorie " + getCategorie() + ", prix : " + nettoyage() + " €";
    }
}
