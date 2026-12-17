/*
 * Auteurs : Adam Ben Amar, Ismaël Gahlouzi, Youssouf Gaye et Othman Errafyqy - BDML 2
 */
package stationLavage;

public class Prestation {

    private char categorie;

    public Prestation(char categorie) {
        this.categorie = categorie;
    }

    public char getCategorie() {
        return categorie;
    }

    public boolean categorieValide() {
        return categorie == 'A' || categorie == 'B' || categorie == 'C';
    }

    protected double majorationLavage() {
        if (categorie == 'B') {
            return 1.5;
        } else if (categorie == 'C') {
            return 1.75;
        }
        return 1.0;
    }

    public double lavage() {
        return 20 * majorationLavage();
    }

    public double sechage() {
        if (categorie == 'B') {
            return 10 * 1.05;
        } else if (categorie == 'C') {
            return 10 * 1.10;
        }
        return 10;
    }

    public double prelavage() {
        return 5 * majorationLavage();
    }

    public double prixInterieur() {
        if (categorie == 'C') {
            return 40;
        }
        return 30;
    }

    public double nettoyage() {
        return lavage() + sechage();
    }

    @Override
    public String toString() {
        return "Prestation de base, catégorie " + categorie + ", prix : " + nettoyage() + " €";
    }
}
