/*
 * Auteurs : Adam Ben Amar, Ismaël Gahlouzi, Youssouf Gaye et Othman Errafyqy - BDML 2
 */
package stationLavage;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Test 1 : Client ===");
        Client c1 = new Client(1, "dupont", "0699999999");
        Client c2 = new Client(2, "petit", "0677777777", "george.petit@free.fr");
        System.out.println(c1);
        System.out.println(c2);
        System.out.println("petit après dupont ? " + c2.placerApres(c1));
        System.out.println("dupont après petit ? " + c1.placerApres(c2));

        System.out.println("\n=== Test 2 : prestations (exemples du sujet : 60, 78 et 75) ===");
        System.out.println(new PrestationExpress('A', true));
        System.out.println(new PrestationExpress('B', false));
        System.out.println(new PrestationSale('B'));
        System.out.println(new PrestationTresSale('A', 3));
        System.out.println(new PrestationTresSale('C', 4));

        Prestation p = new PrestationTresSale('B', 1);
        System.out.println("Détail très sale B, nourriture : prélavage " + p.prelavage()
                + " + lavage " + p.lavage() + " + séchage " + p.sechage()
                + " + intérieur " + p.prixInterieur() + " = " + p.nettoyage());
        System.out.println("Surcoût (après transtypage) : " + ((PrestationTresSale) p).surcout());

        System.out.println("\n=== Test 3 : clients de l'établissement ===");
        Etablissement etab = new Etablissement("Station Clean", LocalDate.of(2026, 12, 7));
        Client martin = etab.ajouter("martin", "0188888888");
        Client dupont = etab.ajouter("dupont", "0699999999");
        Client petit = etab.ajouter("petit", "0677777777", "george.petit@free.fr");
        Client dupont2 = etab.ajouter("dupont", "0611111111");
        System.out.println("Nombre de clients : " + etab.getNbClients());
        System.out.println("rechercher martin : " + etab.rechercher("martin", "0188888888"));
        System.out.println("rechercher martin avec un mauvais numéro : " + etab.rechercher("martin", "0000000000"));

        System.out.println("\n=== Test 4 : recherche de créneaux (choisis un numéro) ===");
        LocalDateTime cr1 = etab.rechercher(LocalDate.of(2026, 12, 8), sc);
        RendezVous rdv1 = etab.ajouter(dupont, cr1, 'B', false);
        System.out.println(rdv1);

        LocalDateTime cr2 = etab.rechercher(LocalTime.of(10, 0), sc);
        RendezVous rdv2 = etab.ajouter(petit, cr2, 'A', 3);
        System.out.println(rdv2);

        System.out.println("\n=== Test 5 : cas refusés (null attendu) ===");
        System.out.println("créneau déjà pris : " + etab.ajouter(martin, cr1, 'A'));
        System.out.println("lundi (fermé) : " + etab.ajouter(martin, LocalDateTime.of(2026, 12, 7, 11, 0), 'A'));
        System.out.println("hors horaires : " + etab.ajouter(martin, LocalDateTime.of(2026, 12, 9, 18, 0), 'A'));
        System.out.println("hors des 7 jours : " + etab.ajouter(martin, LocalDateTime.of(2026, 12, 20, 10, 0), 'A'));
        System.out.println("catégorie invalide : " + etab.ajouter(martin, LocalDateTime.of(2026, 12, 9, 10, 30), 'D'));

        System.out.println();
        etab.afficher();

        sc.close();
    }
}
