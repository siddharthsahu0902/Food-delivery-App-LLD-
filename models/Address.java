package deliveryapp.models;

public class Address {
    private String lane;
    private String postal_code;

    public String getLane() {
        return lane;
    }

    public String getPostal_code() {
        return postal_code;
    }

    public void setLane(String lane) {
        this.lane = lane;
    }

    public void setPostal_code(String postal_code) {
        this.postal_code = postal_code;
    }
}
