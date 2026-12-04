import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Etablissement {
    private static final int NOMBRE_MAX_CLIENTS = 100;
    private static final int NOMBRE_JOURS = 7;
    private static final int NOMBRE_CRENEAUX_PAR_JOUR = 16;
    private static final LocalTime HEURE_OUVERTURE = LocalTime.of(10, 0);
    private static final LocalTime HEURE_FERMETURE = LocalTime.of(18, 0);

    private final String nom;
    private final Client[] clients;
    private int nombreClients;
    private final RendezVous[][] planning;
    private final LocalDate dateDebutPlanning;
    private int prochainNumeroClient;

    public Etablissement(String nom) {
        Objects.requireNonNull(nom, "Le nom de l'établissement ne peut pas être null.");
        if (nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom de l'établissement ne peut pas être vide.");
        }
        this.nom = nom.trim();
        this.dateDebutPlanning = LocalDate.now().plusDays(1);
        this.clients = new Client[NOMBRE_MAX_CLIENTS];
        this.planning = new RendezVous[NOMBRE_CRENEAUX_PAR_JOUR][NOMBRE_JOURS];
        this.prochainNumeroClient = 1;
    }

    public Client rechercher(String nom, String numeroTelephone) {
        Objects.requireNonNull(nom, "Le nom ne peut pas être null.");
        Objects.requireNonNull(numeroTelephone, "Le numéro de téléphone ne peut pas être null.");
        for (int i = 0; i < nombreClients; i++) {
            if (clients[i].getNom().equalsIgnoreCase(nom.trim())
                    && clients[i].getNumeroTelephone().equals(numeroTelephone.trim())) {
                return clients[i];
            }
        }
        return null;
    }

    public Client ajouter(String nom, String numeroTelephone) {
        return ajouterClient(new Client(prochainNumeroClient, nom, numeroTelephone));
    }

    public Client ajouter(String nom, String numeroTelephone, String adresseElectronique) {
        return ajouterClient(new Client(prochainNumeroClient, nom, numeroTelephone, adresseElectronique));
    }

    private Client ajouterClient(Client client) {
        Client dejaPresent = rechercher(client.getNom(), client.getNumeroTelephone());
        if (dejaPresent != null) {
            return dejaPresent;
        }
        if (nombreClients == NOMBRE_MAX_CLIENTS) {
            throw new IllegalStateException("Le nombre maximal de clients est atteint.");
        }

        int position = 0;
        while (position < nombreClients && client.placerApres(clients[position])) {
            position++;
        }
        for (int i = nombreClients; i > position; i--) {
            clients[i] = clients[i - 1];
        }
        clients[position] = client;
        nombreClients++;
        prochainNumeroClient++;
        return client;
    }

    public List<LocalDateTime> creneauxDisponibles(LocalDate jour) {
        Objects.requireNonNull(jour, "Le jour ne peut pas être null.");
        int colonne = indiceJour(jour);
        if (colonne < 0 || jour.getDayOfWeek().getValue() == 1) {
            return Collections.emptyList();
        }
        List<LocalDateTime> resultats = new ArrayList<LocalDateTime>();
        for (int ligne = 0; ligne < NOMBRE_CRENEAUX_PAR_JOUR; ligne++) {
            if (planning[ligne][colonne] == null) {
                resultats.add(LocalDateTime.of(jour, heureDuCreneau(ligne)));
            }
        }
        return Collections.unmodifiableList(resultats);
    }

    public List<LocalDateTime> creneauxDisponibles(LocalTime heure) {
        verifierHeureCreneau(heure);
        List<LocalDateTime> resultats = new ArrayList<LocalDateTime>();
        for (int colonne = 0; colonne < NOMBRE_JOURS; colonne++) {
            LocalDate jour = dateDebutPlanning.plusDays(colonne);
            if (jour.getDayOfWeek().getValue() != 1 && planning[indiceCreneau(heure)][colonne] == null) {
                resultats.add(LocalDateTime.of(jour, heure));
            }
        }
        return Collections.unmodifiableList(resultats);
    }

    public LocalDateTime rechercher(LocalDate jour, int choix) {
        return choisir(creneauxDisponibles(jour), choix);
    }

    public LocalDateTime rechercher(LocalTime heure, int choix) {
        return choisir(creneauxDisponibles(heure), choix);
    }

    private LocalDateTime choisir(List<LocalDateTime> choixPossibles, int choix) {
        if (choix < 0 || choix >= choixPossibles.size()) {
            throw new IllegalArgumentException("Le numéro de créneau choisi n'est pas disponible.");
        }
        return choixPossibles.get(choix);
    }

    public RendezVous ajouter(Client client, LocalDateTime creneau, char categorie, boolean nettoyerInterieur) {
        return ajouterRendezVous(client, creneau, new PrestationExpress(categorie, nettoyerInterieur));
    }

    public RendezVous ajouter(Client client, LocalDateTime creneau, char categorie) {
        return ajouterRendezVous(client, creneau, new PrestationSale(categorie));
    }

    public RendezVous ajouter(Client client, LocalDateTime creneau, char categorie, int typeSalissure) {
        return ajouterRendezVous(client, creneau, new PrestationTresSale(categorie, typeSalissure));
    }

    private RendezVous ajouterRendezVous(Client client, LocalDateTime creneau, Prestation prestation) {
        Objects.requireNonNull(creneau, "Le créneau ne peut pas être null.");
        int colonne = indiceJour(creneau.toLocalDate());
        if (colonne < 0 || creneau.getDayOfWeek().getValue() == 1) {
            throw new IllegalArgumentException("Le rendez-vous doit être dans le planning et un jour d'ouverture.");
        }
        int ligne = indiceCreneau(creneau.toLocalTime());
        if (planning[ligne][colonne] != null) {
            throw new IllegalStateException("Ce créneau est déjà réservé.");
        }
        RendezVous rendezVous = new RendezVous(client, prestation, creneau);
        planning[ligne][colonne] = rendezVous;
        return rendezVous;
    }

    private int indiceJour(LocalDate jour) {
        long decalage = ChronoUnit.DAYS.between(dateDebutPlanning, jour);
        if (decalage < 0 || decalage >= NOMBRE_JOURS) {
            return -1;
        }
        return (int) decalage;
    }

    private static int indiceCreneau(LocalTime heure) {
        verifierHeureCreneau(heure);
        int minutesDepuisOuverture = heure.getHour() * 60 + heure.getMinute()
                - (HEURE_OUVERTURE.getHour() * 60 + HEURE_OUVERTURE.getMinute());
        return minutesDepuisOuverture / 30;
    }

    private static LocalTime heureDuCreneau(int indice) {
        return HEURE_OUVERTURE.plusMinutes(indice * 30L);
    }

    private static void verifierHeureCreneau(LocalTime heure) {
        Objects.requireNonNull(heure, "L'heure ne peut pas être null.");
        if (heure.isBefore(HEURE_OUVERTURE) || !heure.isBefore(HEURE_FERMETURE)
                || heure.getMinute() % 30 != 0 || heure.getSecond() != 0 || heure.getNano() != 0) {
            throw new IllegalArgumentException("L'heure doit correspondre à un créneau entre 10h et 17h30.");
        }
    }

    @Override
    public String toString() {
        StringBuilder resultat = new StringBuilder("Etablissement{nom='")
                .append(nom)
                .append("', clients=[");
        for (int i = 0; i < nombreClients; i++) {
            if (i > 0) {
                resultat.append(", ");
            }
            resultat.append(clients[i]);
        }
        resultat.append("], rendez-vous=[");
        boolean premier = true;
        for (int colonne = 0; colonne < NOMBRE_JOURS; colonne++) {
            for (int ligne = 0; ligne < NOMBRE_CRENEAUX_PAR_JOUR; ligne++) {
                if (planning[ligne][colonne] != null) {
                    if (!premier) {
                        resultat.append(", ");
                    }
                    resultat.append(planning[ligne][colonne]);
                    premier = false;
                }
            }
        }
        return resultat.append("]}").toString();
    }
}
