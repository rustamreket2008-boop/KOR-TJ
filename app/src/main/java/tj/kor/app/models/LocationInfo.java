package tj.kor.app.models;

public class LocationInfo {

    private String id;
    private String name;
    private String region;
    private String district;
    private String address;
    private double latitude;
    private double longitude;
    private boolean active;

    public LocationInfo() {
    }

    public LocationInfo(String id, String name, String region,
                        String district, String address,
                        double latitude, double longitude,
                        boolean active) {
        this.id = id;
        this.name = name;
        this.region = region;
        this.district = district;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.active = active;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
