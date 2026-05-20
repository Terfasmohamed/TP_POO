import java.util.ArrayList;
import java.util.List;

public class Cropzone extends ZONE {
    private List<Crop> Crops;
    public Cropzone(String code, String name) {
        super(code, name);
        this.Crops = new ArrayList<>();
    }

    public void addcrop(Crop crop) {
        Crops.add(crop);
    }

    public void removecrop(Crop crop) {
        Crops.remove(crop);
    }

    public void enregistrerProduction(ProductionRecord record) {
        historiqueProduction.add(record);
    }
    public String genererRapport() {
        StringBuilder rapport = new StringBuilder();
        rapport.append("=== Rapport Zone Culture : ").append(getCode()).append(" - ").append(getName()).append(" ===\n");
        rapport.append("Statut : ").append(getStatus()).append("\n");
        rapport.append("Nombre de cultures : ").append(Crops.size()).append("\n");
        for (Crop crop : Crops) {
            rapport.append("  - ").append(crop.getTypeculture())
                    .append(" | Stade : ").append(crop.getStade())
                    .append(" | Plantation : ").append(crop.getDateplantation())
                    .append(" | Récolte prévue : ").append(crop.getDateprevu())
                    .append("\n");
        }
        return rapport.toString();
    }

    public List<Crop> getCrops() {
        return Crops;
    }

    public List<ProductionRecord> getHistoriqueProduction() {
        return historiqueProduction;
    }
}
