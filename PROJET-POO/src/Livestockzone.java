import java.util.ArrayList;
import java.util.List;

public class Livestockzone extends ZONE {
    private List<Animal> animaux;
    private ProgrammeAlimentation programmeAlimentation;
    private LimitesGeographiques limitesGeographiques;


    public Livestockzone(String code, String name, LimitesGeographiques limitesGeographiques) {
        super(code, name);
        this.animaux = new ArrayList<>();
        this.limitesGeographiques = limitesGeographiques;
    }

    public void addAnimal(Animal animal) {
        animaux.add(animal);
    }

    public void removeAnimal(Animal animal) {
        animaux.remove(animal);
    }
    public void enregistrerProduction(ProductionRecord record) {
        historiqueProduction.add(record);
    }

    public void setProgrammeAlimentation(ProgrammeAlimentation programme) {
        this.programmeAlimentation = programme;
    }

    public List<Animal> getAnimaux() {
        return animaux;
    }

    public ProgrammeAlimentation getProgrammeAlimentation() {
        return programmeAlimentation;
    }

    public LimitesGeographiques getLimitesGeographiques() {
        return limitesGeographiques;
    }

    public List<ProductionRecord> getHistoriqueProduction() {
        return historiqueProduction;
    }

    public int getNombreAnimaux() {
        return animaux.size();
    }
}
