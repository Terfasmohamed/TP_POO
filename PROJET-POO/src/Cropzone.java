import java.util.* ;
public class Cropzone extends ZONE {
    private List<Crop> Crops;
    private float rendementculture;

    public Cropzone (String code,String name){
        super(code,name);
        this.Crops = new ArrayList<>();
        this.rendementculture = 0;
    }
public void addcrop (Crop crop){
        Crops.add(crop);
}
public void removecrop (Crop crop){
        Crops.remove(crop);
}

    public List<Crop> getCrops() {
        return Crops;
    }

    public float getRendementculture() {
        return rendementculture;
    }
}
