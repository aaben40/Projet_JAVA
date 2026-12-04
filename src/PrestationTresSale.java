import java.util.HashMap;
import java.util.Map;

public class PrestationTresSale extends Prestation {
    private static final Map<Integer, Double> SURCOUTS_PRODUITS = new HashMap<Integer, Double>();

    private final int typeSalissure;

    public PrestationTresSale(char categorie, int typeSalissure) {
        super(categorie);
        if (typeSalissure <= 0) {
            throw new IllegalArgumentException("Le type de salissure doit être un entier positif.");
        }
        this.typeSalissure = typeSalissure;
    }

    public int getTypeSalissure() {
        return typeSalissure;
    }

    public static void definirSurcoutProduit(int typeSalissure, double surcout) {
        if (typeSalissure <= 0) {
            throw new IllegalArgumentException("Le type de salissure doit être un entier positif.");
        }
        SURCOUTS_PRODUITS.put(typeSalissure, verifierMontant(surcout, "Le surcoût du produit"));
    }

    private double surcoutProduitParPhase() {
        Double surcout = SURCOUTS_PRODUITS.get(typeSalissure);
        if (surcout == null) {
            throw new IllegalStateException(
                    "Aucun tarif produit n'est défini pour le type de salissure " + typeSalissure + ".");
        }
        return surcout;
    }

    @Override
    public double lavage() {
        return super.lavage() + surcoutProduitParPhase();
    }

    @Override
    public double prelavage() {
        return super.prelavage() + surcoutProduitParPhase();
    }

    @Override
    public double nettoyage() {
        return prelavage() + lavage() + sechage() + nettoyageInterieur();
    }

    @Override
    public String toString() {
        return "PrestationTresSale{categorie=" + getCategorie()
                + ", typeSalissure=" + typeSalissure + "}";
    }
}
