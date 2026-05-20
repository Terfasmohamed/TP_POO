public class LimitesGeographiques {
    private double xmin;
    private double xmax;
    private double ymin;
    private double ymax;

    public LimitesGeographiques(double xmin, double xmax, double ymin, double ymax) {
        this.xmin = xmin;
        this.xmax = xmax;
        this.ymin = ymin;
        this.ymax = ymax;
    }


    public boolean contient(double latitude, double longitude) {
        return latitude >= xmin && latitude <= xmax && longitude >= ymin && longitude <= ymax;
    }

    public double getLatitudeMin() {
        return xmin;
    }

    public void setLatitudeMin(double xmin) {
        this.xmin = xmin;
    }

    public double getLatitudeMax() {
        return xmax;
    }

    public void setLatitudeMax(double xmax) {
        this.xmax = xmax;
    }

    public double getLongitudeMin() {
        return ymin;
    }

    public void setLongitudeMin(double ymin) {
        this.ymin = ymin;
    }

    public double getLongitudeMax() {
        return ymax;
    }

    public void setLongitudeMax(double ymax) {
        this.ymax = ymax;
    }
}
