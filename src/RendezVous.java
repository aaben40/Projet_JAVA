import java.time.LocalDateTime;
import java.util.Objects;

public class RendezVous {
    private final Client client;
    private final Prestation prestation;
    private final double prix;
    private final LocalDateTime creneau;

    public RendezVous(Client client, Prestation prestation, LocalDateTime creneau) {
        this.client = Objects.requireNonNull(client, "Le client ne peut pas être null.");
        this.prestation = Objects.requireNonNull(prestation, "La prestation ne peut pas être null.");
        this.creneau = Objects.requireNonNull(creneau, "Le créneau ne peut pas être null.");
        this.prix = verifierPrix(prestation.nettoyage());
    }

    private static double verifierPrix(double prix) {
        if (Double.isNaN(prix) || Double.isInfinite(prix) || prix < 0.0) {
            throw new IllegalArgumentException("Le prix du rendez-vous doit être positif ou nul.");
        }
        return prix;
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

    public LocalDateTime getCreneau() {
        return creneau;
    }

    @Override
    public String toString() {
        return "RendezVous{client=" + client.getNom()
                + ", creneau=" + creneau
                + ", prestation=" + prestation
                + ", prix=" + String.format("%.2f", prix) + " €}";
    }
}
