public class ProgrammeAlimentation {
    private String typealiment;
    private float quantiteParRepas;
    private int nombreRepasParJour;

    public ProgrammeAlimentation(String typealiment, float quantiteParRepas, int nombreRepasParJour) {
        this.typealiment = typealiment;
        this.quantiteParRepas = quantiteParRepas;
        this.nombreRepasParJour = nombreRepasParJour;
    }

    public String getTypealiment() {
        return typealiment;
    }

    public void setTypealiment(String typealiment) {
        this.typealiment = typealiment;
    }

    public float getQuantiteParRepas() {
        return quantiteParRepas;
    }

    public void setQuantiteParRepas(float quantiteParRepas) {
        this.quantiteParRepas = quantiteParRepas;
    }

    public int getNombreRepasParJour() {
        return nombreRepasParJour;
    }

    public void setNombreRepasParJour(int nombreRepasParJour) {
        this.nombreRepasParJour = nombreRepasParJour;
    }

    public float getQuantiteTotaleParJour() {
        return quantiteParRepas * nombreRepasParJour;
    }
}
