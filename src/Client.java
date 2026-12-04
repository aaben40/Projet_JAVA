import java.util.Objects;

public class Client {
    private final int numeroClient;
    private final String nom;
    private final String numeroTelephone;
    private final String adresseElectronique;

    public Client(int numeroClient, String nom, String numeroTelephone) {
        this(numeroClient, nom, numeroTelephone, null);
    }

    public Client(int numeroClient, String nom, String numeroTelephone, String adresseElectronique) {
        if (numeroClient <= 0) {
            throw new IllegalArgumentException("Le numéro de client doit être positif.");
        }
        this.numeroClient = numeroClient;
        this.nom = texteObligatoire(nom, "Le nom");
        this.numeroTelephone = texteObligatoire(numeroTelephone, "Le numéro de téléphone");
        this.adresseElectronique = adresseElectronique == null || adresseElectronique.trim().isEmpty()
                ? null : adresseElectronique.trim();
    }

    private static String texteObligatoire(String valeur, String nomChamp) {
        Objects.requireNonNull(valeur, nomChamp + " ne peut pas être null.");
        String resultat = valeur.trim();
        if (resultat.isEmpty()) {
            throw new IllegalArgumentException(nomChamp + " ne peut pas être vide.");
        }
        return resultat;
    }

    public int getNumeroClient() {
        return numeroClient;
    }

    public String getNom() {
        return nom;
    }

    public String getNumeroTelephone() {
        return numeroTelephone;
    }

    public String getAdresseElectronique() {
        return adresseElectronique;
    }

    public boolean placerApres(Client autre) {
        Objects.requireNonNull(autre, "Le client à comparer ne peut pas être null.");
        int comparaisonNom = nom.compareToIgnoreCase(autre.nom);
        if (comparaisonNom != 0) {
            return comparaisonNom > 0;
        }
        int comparaisonNomCasse = nom.compareTo(autre.nom);
        if (comparaisonNomCasse != 0) {
            return comparaisonNomCasse > 0;
        }
        return numeroTelephone.compareTo(autre.numeroTelephone) > 0;
    }

    @Override
    public String toString() {
        return "Client{numeroClient=" + numeroClient
                + ", nom='" + nom + '\''
                + ", numeroTelephone='" + numeroTelephone + '\''
                + ", adresseElectronique='" + (adresseElectronique == null ? "non renseignée" : adresseElectronique)
                + "'}";
    }
}
