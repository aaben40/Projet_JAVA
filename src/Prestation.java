public abstract class Prestation {
    private final char categorie;

    protected Prestation(char categorie) {
        if (categorie != 'A' && categorie != 'B' && categorie != 'C') {
            throw new IllegalArgumentException("La catégorie du véhicule doit être A, B ou C.");
        }
        this.categorie = categorie;
    }

    public char getCategorie() {
        return categorie;
    }

    public double lavage() {
        switch (categorie) {
            case 'A':
                return 20.0;
            case 'B':
                return 30.0;
            case 'C':
                return 35.0;
            default:
                throw new IllegalStateException("Catégorie de véhicule inconnue.");
        }
    }

    public double sechage() {
        switch (categorie) {
            case 'A':
                return 10.0;
            case 'B':
                return 10.5;
            case 'C':
                return 11.0;
            default:
                throw new IllegalStateException("Catégorie de véhicule inconnue.");
        }
    }

    public double prelavage() {
        switch (categorie) {
            case 'A':
                return 5.0;
            case 'B':
                return 7.5;
            case 'C':
                return 8.75;
            default:
                throw new IllegalStateException("Catégorie de véhicule inconnue.");
        }
    }

    protected double nettoyageInterieur() {
        return categorie == 'C' ? 40.0 : 30.0;
    }

    public abstract double nettoyage();

    protected static double verifierMontant(double montant, String description) {
        if (Double.isNaN(montant) || Double.isInfinite(montant) || montant < 0.0) {
            throw new IllegalArgumentException(description + " doit être un montant positif ou nul.");
        }
        return montant;
    }

    @Override
    public String toString() {
        return "Prestation{categorie=" + categorie + "}";
    }
}
