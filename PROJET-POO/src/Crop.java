import java.time.LocalDate;
public class Crop {
    private Typeculture typeculture;
    private LocalDate dateplantation;
    private LocalDate daterecolte;
    private LocalDate dateprevu;
    private Stadecroissance stade;
    private float phoptimale;
    private float humiditesoloptimale;
    private float mintemperature;
    private float maxtemperature;
    private float minhumidity;
    private float maxhumidity;

    public Crop(LocalDate dateplantation, LocalDate dateprevu, LocalDate daterecolte , Typeculture typeculture, Stadecroissance stade, float phoptimale, float humiditesoloptimale, float mintemperature, float maxtemperature, float minhumidity, float maxhumidity ){
        this.dateplantation = dateplantation;
        this.daterecolte = daterecolte;
        this.dateprevu = dateprevu;
        this.typeculture = typeculture;
        this.stade = stade;
        this.phoptimale = phoptimale;
        this.humiditesoloptimale = humiditesoloptimale;
        this.mintemperature =mintemperature;
        this.maxtemperature = maxtemperature;
        this.minhumidity = minhumidity;
        this.maxhumidity = maxhumidity;
    }

    public float getHumiditesoloptimale() {
        return humiditesoloptimale;
    }

    public float getMaxhumidity() {
        return maxhumidity;
    }

    public float getMaxtemperature() {
        return maxtemperature;
    }

    public float getMinhumidity() {
        return minhumidity;
    }

    public float getMintemperature() {
        return mintemperature;
    }

    public float getPhoptimale() {
        return phoptimale;
    }

    public Stadecroissance getStade() {
        return stade;
    }

    public LocalDate getDateplantation() {
        return dateplantation;
    }

    public LocalDate getDateprevu() {
        return dateprevu;
    }

    public LocalDate getDaterecolte() {
        return daterecolte;
    }

    public Typeculture getTypeculture() {
        return typeculture;
    }

    public void setHumiditesoloptimale(float humiditesoloptimale) {
        this.humiditesoloptimale = humiditesoloptimale;
    }

    public void setMaxhumidity(float maxhumidity) {
        this.maxhumidity = maxhumidity;
    }

    public void setMaxtemperature(float maxtemperature) {
        this.maxtemperature = maxtemperature;
    }

    public void setMinhumidity(float minhumidity) {
        this.minhumidity = minhumidity;
    }

    public void setMintemperature(float mintemperature) {
        this.mintemperature = mintemperature;
    }

    public void setStade(Stadecroissance stade) {
        this.stade = stade;
    }

    public void setPhoptimale(float phoptimale) {
        this.phoptimale = phoptimale;
    }

}
