/*
 * Auteurs : Adam Ben Amar, Ismaël Gahlouzi, Youssouf Gaye et Othman Errafyqy - BDML 2
 */
package stationLavage;

import java.time.LocalDateTime;

public class RendezVous {

    private LocalDateTime creneau;
    private Client client;
    private Prestation prestation;
    private double prix;

    public RendezVous(LocalDateTime creneau, Client client, Prestation prestation) {
        this.creneau = creneau;
        this.client = client;
        this.prestation = prestation;
        this.prix = prestation.nettoyage();
    }

    public LocalDateTime getCreneau() {
        return creneau;
    }

    public Client getClient() {
        return client;
    }

    public Prestation getPrestation() {
        return prestation;
    }

    public double getPrix() {
        return prix;
    }

    @Override
    public String toString() {
        return "Rendez-vous le " + creneau + "\n  " + client + "\n  " + prestation + "\n  Prix : " + prix + " €";
    }
}
