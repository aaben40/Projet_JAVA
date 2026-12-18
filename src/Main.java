import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        testerClients();
        testerTarifs();
        testerRendezVousEtPlanning();
        System.out.println("\nTest de l'affichage des objets avec toString() :");
        afficherToStringDisponibles();
    }

    private static void testerClients() {
        Etablissement etablissement = new Etablissement("Station Auto Pro");
        Client dupont = etablissement.ajouter("Dupont", "0600000000", "dupont@example.com");
        Client martin = etablissement.ajouter("Martin", "0611111111");
        Client arnaud = etablissement.ajouter("Arnaud", "0622222222");

        verifier(dupont.getNumeroClient() == 1, "Premier numéro de client");
        verifier(martin.getNumeroClient() == 2, "Numérotation continue");
        verifier(arnaud.getNumeroClient() == 3, "Numérotation après insertion triée");
        verifier(etablissement.rechercher("Dupont", "0600000000") == dupont, "Recherche d'un client existant");
        verifier(etablissement.rechercher("Inconnu", "0000000000") == null, "Recherche d'un client absent");
        verifier(martin.placerApres(dupont), "Comparaison lexicographique");

        String affichage = etablissement.toString();
        verifier(affichage.indexOf("nom='Arnaud'") < affichage.indexOf("nom='Dupont'"),
                "Tri lexicographique des clients");
        verifier(affichage.indexOf("nom='Dupont'") < affichage.indexOf("nom='Martin'"),
                "Tri lexicographique des clients");
        System.out.println("OK : création, recherche, numérotation et tri des clients");
    }

    private static void testerTarifs() {
        verifierMontant(30.0, new PrestationExpress('A', false).nettoyage(), "Express A sans intérieur");
        verifierMontant(60.0, new PrestationExpress('A', true).nettoyage(), "Express A avec intérieur");
        verifierMontant(70.5, new PrestationExpress('B', true).nettoyage(), "Express B avec intérieur");
        verifierMontant(86.0, new PrestationExpress('C', true).nettoyage(), "Express C avec intérieur");

        verifierMontant(65.0, new PrestationSale('A').nettoyage(), "Véhicule sale A");
        verifierMontant(78.0, new PrestationSale('B').nettoyage(), "Véhicule sale B");
        verifierMontant(94.75, new PrestationSale('C').nettoyage(), "Véhicule sale C");

        // Montant de démonstration uniquement : le sujet ne fournit pas le prix du produit.
        PrestationTresSale.definirSurcoutProduit(2, 5.0);
        PrestationTresSale tresSale = new PrestationTresSale('B', 2);
        verifierMontant(35.0, tresSale.lavage(), "Lavage très sale B avec produit");
        verifierMontant(12.5, tresSale.prelavage(), "Prélavage très sale B avec produit");
        verifierMontant(88.0, tresSale.nettoyage(), "Nettoyage très sale B avec produit");
        verifier(tresSale.toString().contains("typeSalissure=2"), "Type de salissure affiché");
        System.out.println("OK : calcul des tarifs pour les trois catégories");
    }

    private static void testerRendezVousEtPlanning() {
        Etablissement etablissement = new Etablissement("Station de test");
        Client clientExpress = etablissement.ajouter("Client A", "0600000001");
        Client clientSale = etablissement.ajouter("Client B", "0600000002");
        Client clientTresSale = etablissement.ajouter("Client C", "0600000003");

        LocalDate premierJour = LocalDate.now().plusDays(1);
        while (premierJour.getDayOfWeek().getValue() == 1) {
            premierJour = premierJour.plusDays(1);
        }

        List<LocalDateTime> creneauxDuJour = etablissement.creneauxDisponibles(premierJour);
        verifier(creneauxDuJour.size() == 16, "16 créneaux de 30 minutes par jour");
        verifier(creneauxDuJour.get(0).toLocalTime().equals(LocalTime.of(10, 0)), "Premier créneau à 10h");
        verifier(creneauxDuJour.get(15).toLocalTime().equals(LocalTime.of(17, 30)), "Dernier créneau à 17h30");

        LocalDate lundi = premierJour;
        for (int i = 0; i < 7 && lundi.getDayOfWeek().getValue() != 1; i++) {
            lundi = lundi.plusDays(1);
        }
        verifier(lundi.getDayOfWeek().getValue() == 1, "Un lundi présent dans le planning");
        verifier(etablissement.creneauxDisponibles(lundi).isEmpty(), "Établissement fermé le lundi");

        LocalDateTime creneauExpress = etablissement.rechercher(premierJour, 0);
        RendezVous rendezVousExpress = etablissement.ajouter(clientExpress, creneauExpress, 'A', false);
        verifierMontant(30.0, rendezVousExpress.getPrix(), "Prix du rendez-vous express");

        LocalDateTime creneauSale = etablissement.rechercher(LocalTime.of(10, 0), 0);
        RendezVous rendezVousSale = etablissement.ajouter(clientSale, creneauSale, 'B');
        verifierMontant(78.0, rendezVousSale.getPrix(), "Prix du rendez-vous sale");

        LocalDateTime creneauTresSale = etablissement.rechercher(premierJour, 1);
        RendezVous rendezVousTresSale = etablissement.ajouter(clientTresSale, creneauTresSale, 'B', 2);
        verifierMontant(88.0, rendezVousTresSale.getPrix(), "Prix du rendez-vous très sale");

        String affichage = etablissement.toString();
        verifier(affichage.contains("RendezVous"), "Rendez-vous affichés par l'établissement");
        verifier(rendezVousExpress.getPrestation() instanceof PrestationExpress, "Prestation express enregistrée");
        verifier(rendezVousSale.getPrestation() instanceof PrestationSale, "Prestation sale enregistrée");
        verifier(rendezVousTresSale.getPrestation() instanceof PrestationTresSale,
                "Prestation très sale enregistrée");
        System.out.println("OK : créneaux, fermeture du lundi et ajout des trois rendez-vous");
    }

    private static void afficherToStringDisponibles() {
        System.out.println("\n--- Affichage des objets avec toString() ---");

        Etablissement etablissement = new Etablissement("Station Auto Pro");
        Client client = etablissement.ajouter("Dupont", "0600000000", "dupont@example.com");

        Prestation express = new PrestationExpress('A', true);
        Prestation sale = new PrestationSale('B');
        PrestationTresSale.definirSurcoutProduit(2, 5.0);
        Prestation tresSale = new PrestationTresSale('C', 2);

        LocalDate jour = LocalDate.now().plusDays(1);
        if (jour.getDayOfWeek().getValue() == 1) {
            jour = jour.plusDays(1);
        }
        LocalDateTime creneau = etablissement.rechercher(jour, 0);
        RendezVous rendezVous = etablissement.ajouter(client, creneau, 'A', true);

        System.out.println("Client : " + client.toString());
        System.out.println("Etablissement : " + etablissement.toString());
        System.out.println("Prestation express : " + express.toString());
        System.out.println("Prestation sale : " + sale.toString());
        System.out.println("Prestation très sale : " + tresSale.toString());
        System.out.println("Rendez-vous : " + rendezVous.toString());
    }

    private static void verifierMontant(double attendu, double obtenu, String test) {
        verifier(Math.abs(attendu - obtenu) < 0.001,
                test + " (attendu " + attendu + ", obtenu " + obtenu + ")");
    }

    private static void verifier(boolean condition, String test) {
        if (!condition) {
            throw new AssertionError("Échec du test : " + test);
        }
    }
}
