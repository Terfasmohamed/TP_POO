import java.time.LocalDate;

public class ProductionRecord {
    private LocalDate date;
    private float valeur;
    private String unite;
    private TypeProduction typeProduction;

    public ProductionRecord(LocalDate date, float valeur, String unite, TypeProduction typeProduction) {
        this.date = date;
        this.valeur = valeur;
        this.unite = unite;
        this.typeProduction = typeProduction;
    }

    public LocalDate getDate() {
        return date;
    }

    public float getValeur() {
        return valeur;
    }

    public void setValeur(float valeur) {
        this.valeur = valeur;
    }

    public String getUnite() {
        return unite;
    }

    public TypeProduction getTypeProduction() {
        return typeProduction;
    }
}
