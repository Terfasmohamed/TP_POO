public abstract class ZONE {
    private String code;
    private String name;
    private Statuszone status;

    public ZONE (String code,String name){
        this.code = code;
        this.name = name;
        this.status = Statuszone.active;
    }
    public void suspend(){
        this.status = Statuszone.suspended;
    }
    public void activate(){
        this.status = Statuszone.active;
    }

    public String getName() {
        return name;
    }

    public Statuszone getStatus() {
        return status;
    }

    public String getCode() {
        return code;
    }

    public void setName(String name) {
        this.name = name;
    }

}
