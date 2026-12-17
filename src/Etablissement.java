/*
 * Auteurs : Adam Ben Amar, Ismaël Gahlouzi, Youssouf Gaye et Othman Errafyqy - BDML 2
 */
package stationLavage;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Etablissement {

    private final int MAX_CLIENTS = 100;
    private final int NB_CRENEAUX = 16;
    private final int NB_JOURS = 7;
    private final LocalTime OUVERTURE = LocalTime.of(10, 0);

    private String nom;
    private Client[] clients;
    private int nbClients;
    private int prochainNumero;
    private LocalDate dateDebut;
    private RendezVous[][] planning;

    public Etablissement(String nom) {
        this(nom, LocalDate.now().plusDays(1));
    }

    public Etablissement(String nom, LocalDate dateDebut) {
        this.nom = nom;
        this.clients = new Client[MAX_CLIENTS];
        this.nbClients = 0;
        this.prochainNumero = 1;
        this.dateDebut = dateDebut;
        this.planning = new RendezVous[NB_CRENEAUX][NB_JOURS];
    }

    public Client rechercher(String nom, String telephone) {
        for (int i = 0; i < nbClients; i++) {
            if (clients[i].getNom().equals(nom) && clients[i].getTelephone().equals(telephone)) {
                return clients[i];
            }
        }
        return null;
    }

    public Client ajouter(String nom, String telephone) {
        return inserer(new Client(prochainNumero, nom, telephone));
    }

    public Client ajouter(String nom, String telephone, String email) {
        return inserer(new Client(prochainNumero, nom, telephone, email));
    }

    private Client inserer(Client nouveau) {
        if (nbClients == MAX_CLIENTS) {
            return null;
        }
        int i = nbClients;
        while (i > 0 && clients[i - 1].placerApres(nouveau)) {
            clients[i] = clients[i - 1];
            i--;
        }
        clients[i] = nouveau;
        nbClients++;
        prochainNumero++;
        return nouveau;
    }

    private boolean estOuvert(LocalDate jour) {
        return jour.getDayOfWeek() != DayOfWeek.MONDAY;
    }

    private int indexLigne(LocalTime heure) {
        long minutes = OUVERTURE.until(heure, ChronoUnit.MINUTES);
        if (minutes < 0 || minutes % 30 != 0 || minutes / 30 >= NB_CRENEAUX) {
            return -1;
        }
        return (int) (minutes / 30);
    }

    private int indexColonne(LocalDate jour) {
        long jours = dateDebut.until(jour, ChronoUnit.DAYS);
        if (jours < 0 || jours >= NB_JOURS) {
            return -1;
        }
        return (int) jours;
    }

    public boolean estDisponible(LocalDateTime creneau) {
        int ligne = indexLigne(creneau.toLocalTime());
        int colonne = indexColonne(creneau.toLocalDate());
        if (ligne < 0 || colonne < 0) {
            return false;
        }
        return estOuvert(creneau.toLocalDate()) && planning[ligne][colonne] == null;
    }

    public LocalTime[] creneauxDisponibles(LocalDate jour) {
        int nb = 0;
        for (int l = 0; l < NB_CRENEAUX; l++) {
            if (estDisponible(LocalDateTime.of(jour, OUVERTURE.plusMinutes(30 * l)))) {
                nb++;
            }
        }
        LocalTime[] libres = new LocalTime[nb];
        int k = 0;
        for (int l = 0; l < NB_CRENEAUX; l++) {
            LocalTime heure = OUVERTURE.plusMinutes(30 * l);
            if (estDisponible(LocalDateTime.of(jour, heure))) {
                libres[k] = heure;
                k++;
            }
        }
        return libres;
    }

    public LocalDate[] joursDisponibles(LocalTime heure) {
        int nb = 0;
        for (int c = 0; c < NB_JOURS; c++) {
            if (estDisponible(LocalDateTime.of(dateDebut.plusDays(c), heure))) {
                nb++;
            }
        }
        LocalDate[] libres = new LocalDate[nb];
        int k = 0;
        for (int c = 0; c < NB_JOURS; c++) {
            LocalDate jour = dateDebut.plusDays(c);
            if (estDisponible(LocalDateTime.of(jour, heure))) {
                libres[k] = jour;
                k++;
            }
        }
        return libres;
    }

    private String nomJour(LocalDate jour) {
        String nomDuJour;
        switch (jour.getDayOfWeek().getValue()) {
            case 1:
                nomDuJour = "lundi";
                break;
            case 2:
                nomDuJour = "mardi";
                break;
            case 3:
                nomDuJour = "mercredi";
                break;
            case 4:
                nomDuJour = "jeudi";
                break;
            case 5:
                nomDuJour = "vendredi";
                break;
            case 6:
                nomDuJour = "samedi";
                break;
            default:
                nomDuJour = "dimanche";
                break;
        }
        return nomDuJour;
    }

    public LocalDateTime rechercher(LocalDate jour, Scanner sc) {
        LocalTime[] libres = creneauxDisponibles(jour);
        if (libres.length == 0) {
            System.out.println("Aucun créneau disponible le " + nomJour(jour) + " " + jour + ".");
            return null;
        }
        System.out.println("Heures disponibles le " + nomJour(jour) + " " + jour + " :");
        for (int i = 0; i < libres.length; i++) {
            System.out.println((i + 1) + ") " + libres[i]);
        }
        int choix;
        do {
            System.out.print("Votre choix (1-" + libres.length + ") : ");
            choix = sc.nextInt();
        } while (choix < 1 || choix > libres.length);
        sc.nextLine();
        return LocalDateTime.of(jour, libres[choix - 1]);
    }

    public LocalDateTime rechercher(LocalTime heure, Scanner sc) {
        LocalDate[] libres = joursDisponibles(heure);
        if (libres.length == 0) {
            System.out.println("Aucun jour disponible à " + heure + ".");
            return null;
        }
        System.out.println("Jours disponibles à " + heure + " :");
        for (int i = 0; i < libres.length; i++) {
            System.out.println((i + 1) + ") " + nomJour(libres[i]) + " " + libres[i]);
        }
        int choix;
        do {
            System.out.print("Votre choix (1-" + libres.length + ") : ");
            choix = sc.nextInt();
        } while (choix < 1 || choix > libres.length);
        sc.nextLine();
        return LocalDateTime.of(libres[choix - 1], heure);
    }

    public RendezVous ajouter(Client client, LocalDateTime creneau, char categorie, boolean interieur) {
        return placer(client, creneau, new PrestationExpress(categorie, interieur));
    }

    public RendezVous ajouter(Client client, LocalDateTime creneau, char categorie) {
        return placer(client, creneau, new PrestationSale(categorie));
    }

    public RendezVous ajouter(Client client, LocalDateTime creneau, char categorie, int typeSalissure) {
        return placer(client, creneau, new PrestationTresSale(categorie, typeSalissure));
    }

    private RendezVous placer(Client client, LocalDateTime creneau, Prestation prestation) {
        if (client == null || !prestation.categorieValide() || !estDisponible(creneau)) {
            return null;
        }
        RendezVous rdv = new RendezVous(creneau, client, prestation);
        planning[indexLigne(creneau.toLocalTime())][indexColonne(creneau.toLocalDate())] = rdv;
        return rdv;
    }

    public int getNbClients() {
        return nbClients;
    }

    private String completer(String texte, int largeur) {
        while (texte.length() < largeur) {
            texte = texte + " ";
        }
        return texte;
    }

    private String planningVersTexte() {
        String texte = completer("Heure", 7);
        for (int c = 0; c < NB_JOURS; c++) {
            LocalDate jour = dateDebut.plusDays(c);
            String etiquette = nomJour(jour).substring(0, 3) + " " + jour.toString().substring(5, 10);
            texte = texte + completer(etiquette, 11);
        }
        texte = texte + "\n";
        for (int l = 0; l < NB_CRENEAUX; l++) {
            texte = texte + completer(OUVERTURE.plusMinutes(30 * l).toString(), 7);
            for (int c = 0; c < NB_JOURS; c++) {
                String etat;
                if (!estOuvert(dateDebut.plusDays(c))) {
                    etat = "fermé";
                } else if (planning[l][c] == null) {
                    etat = "libre";
                } else {
                    etat = "occupé";
                }
                texte = texte + completer(etat, 11);
            }
            texte = texte + "\n";
        }
        return texte;
    }

    @Override
    public String toString() {
        String texte = "===== " + nom + " =====\n";
        texte = texte + "Clients (" + nbClients + ") :\n";
        for (int i = 0; i < nbClients; i++) {
            texte = texte + "  " + clients[i] + "\n";
        }
        texte = texte + "Planning :\n" + planningVersTexte();
        return texte;
    }

    public void afficher() {
        System.out.println(this);
    }
}
