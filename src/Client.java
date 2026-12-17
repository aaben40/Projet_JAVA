/*
 * Auteurs : Adam Ben Amar, Ismaël Gahlouzi, Youssouf Gaye et Othman Errafyqy - BDML 2
 */
package stationLavage;

public class Client {

    private int numero;
    private String nom;
    private String telephone;
    private String email;

    public Client(int numero, String nom, String telephone) {
        this.numero = numero;
        this.nom = nom;
        this.telephone = telephone;
        this.email = null;
    }

    public Client(int numero, String nom, String telephone, String email) {
        this(numero, nom, telephone);
        this.email = email;
    }

    public int getNumero() {
        return numero;
    }

    public String getNom() {
        return nom;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getEmail() {
        return email;
    }

    public boolean placerApres(Client autre) {
        int comparaison = this.nom.compareTo(autre.nom);
        if (comparaison == 0) {
            comparaison = this.telephone.compareTo(autre.telephone);
        }
        return comparaison > 0;
    }

    @Override
    public String toString() {
        String texte = "Client n°" + numero + " : " + nom + ", tél. " + telephone;
        if (email != null) {
            texte = texte + ", email : " + email;
        }
        return texte;
    }
}
