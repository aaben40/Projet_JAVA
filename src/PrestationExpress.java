public class PrestationExpress extends Prestation {
    private final boolean nettoyerInterieur;

    public PrestationExpress(char categorie, boolean nettoyerInterieur) {
        super(categorie);
        this.nettoyerInterieur = nettoyerInterieur;
    }

    public boolean isNettoyerInterieur() {
        return nettoyerInterieur;
    }

    @Override
    public double nettoyage() {
        return lavage() + sechage() + (nettoyerInterieur ? nettoyageInterieur() : 0.0);
    }

    @Override
    public String toString() {
        return "PrestationExpress{categorie=" + getCategorie()
                + ", nettoyerInterieur=" + nettoyerInterieur + "}";
    }
}
