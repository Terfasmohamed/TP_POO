import java.util.ArrayList;
import java.util.List;

public class Animal {
    private int id;
    private int age;
    private float poid;
    private Sante sante;
    private Typeanimal typeanimal;
    private String espece;
    private List<EvenementSanitaire> historiqueSante;

    public Animal(int id, String espece, int age, float poid, Typeanimal typeanimal) {
        this.id = id;
        this.espece = espece;
        this.age = age;
        this.poid = poid;
        this.sante = Sante.sain;
        this.typeanimal = typeanimal;
        this.historiqueSante = new ArrayList<>();
    }

    public void ajouterEvenement(EvenementSanitaire evenement) {
        this.historiqueSante.add(evenement);
        if (evenement.getType() == Sante.malade) {
            this.sante = Sante.malade;
        } else if (evenement.getType() == Sante.enquarantaine) {
            this.sante = Sante.enquarantaine;
        } else if (evenement.getType() == Sante.sain) {
            this.sante = Sante.sain;
        }
            this.poid = evenement.getNouveauPoids();
    }

    public int getId() {
        return id;
    }

    public int getAge() {
        return age;
    }

    public float getPoid() {
        return poid;
    }

    public void setPoid(float poid) {
        this.poid = poid;
    }

    public Sante getSante() {
        return sante;
    }

    public void setSante(Sante sante) {
        this.sante = sante;
    }

    public Typeanimal getTypeanimal() {
        return typeanimal;
    }

    public String getEspece() {
        return espece;
    }

    public void setEspece(String espece) {
        this.espece = espece;
    }

    public List<EvenementSanitaire> getHistoriqueSante() {
        return historiqueSante;
    }
}
