import java.util.List;

public class Aquazone extends ZONE {
    private int nombreAnimaux;
    private String espece;
    private ProgrammeAlimentation programmeAlimentation;


    public Aquazone(String code, String name, String espece, int nombreAnimaux) {
        super(code, name);
        this.espece = espece;
        this.nombreAnimaux = nombreAnimaux;
    }

    public void enregistrerProduction(ProductionRecord record) {
        historiqueProduction.add(record);
    }

    public void setProgrammeAlimentation(ProgrammeAlimentation programme) {
        this.programmeAlimentation = programme;
    }

    public int getNombreAnimaux() {
        return nombreAnimaux;
    }

    public void setNombreAnimaux(int nombreAnimaux) {
        this.nombreAnimaux = nombreAnimaux;
    }

    public String getEspece() {
        return espece;
    }

    public void setEspece(String espece) {
        this.espece = espece;
    }

    public ProgrammeAlimentation getProgrammeAlimentation() {
        return programmeAlimentation;
    }

    public List<ProductionRecord> getHistoriqueProduction() {
        return historiqueProduction;
    }
}
