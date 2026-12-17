/*
 * Auteurs : Adam Ben Amar, Ismaël Gahlouzi, Youssouf Gaye et Othman Errafyqy - BDML 2
 */
package stationLavage;

public class PrestationExpress extends Prestation {

    private boolean nettoyerInterieur;

    public PrestationExpress(char categorie, boolean nettoyerInterieur) {
        super(categorie);
        this.nettoyerInterieur = nettoyerInterieur;
    }

    public boolean isNettoyerInterieur() {
        return nettoyerInterieur;
    }

    @Override
    public double nettoyage() {
        double prix = super.nettoyage();
        if (nettoyerInterieur) {
            prix = prix + prixInterieur();
        }
        return prix;
    }

    @Override
    public String toString() {
        String interieur = nettoyerInterieur ? "oui" : "non";
        return "Prestation express, catégorie " + getCategorie() + ", intérieur : " + interieur
                + ", prix : " + nettoyage() + " €";
    }
}
