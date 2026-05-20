import java.time.LocalDate;

public class EvenementSanitaire {
    private LocalDate date;
    private Sante type;
    private float nouveauPoids; // 0 si pas de changement de poids

    public EvenementSanitaire(LocalDate date, Sante type, float nouveauPoids) {
        this.date = date;
        this.type = type;
        this.nouveauPoids = nouveauPoids;
    }

    public LocalDate getDate() {
        return date;
    }

    public Sante getType() {
        return type;
    }


    public float getNouveauPoids() {
        return nouveauPoids;
    }

    public void setNouveauPoids(float nouveauPoids) {
        this.nouveauPoids = nouveauPoids;
    }
}
