package Model;

public abstract class Property {

    // initializing attributes

    private String propertyID;
    private PropertyType propertyType;
    private int squareMetersArea;
    private int totalRooms;
    private int totalBathrooms;
    private PropertyStatus propertyStatus;
    private CityZone zone;
    private PropertyOwner propertyOwner;

    // constructor

    public Property(String propertyID, PropertyType propertyType, int squareMetersArea, int totalRooms, int totalBathrooms, PropertyStatus propertyStatus, CityZone zone) {
        this.propertyID = propertyID;
        this.propertyType = propertyType;
        this.squareMetersArea = squareMetersArea;
        this.totalRooms = totalRooms;
        this.totalBathrooms = totalBathrooms;
        this.propertyStatus = propertyStatus;
        this.zone = zone;
        
    }
    
    // getter functions

    public String getPropertyID() {
        return this.propertyID;
    }

    public PropertyType getPropertyType() {
        return this.propertyType;
    }

    public int getSquareMetersArea() {
        return this.squareMetersArea;
    }

    public int getTotalRooms() {
        return this.totalRooms;
    }

    public int getTotalBathrooms() {
        return this.totalBathrooms;
    }

    public PropertyStatus getPropertyStatus() {
        return this.propertyStatus;
    }

    public CityZone getZone() {
        return this.zone;
    }

    // setter functions

    public void setPropertyID(String propertyID) {
        this.propertyID = propertyID;
    }

    public void setPropertyType(PropertyType propertyType) {
        this.propertyType = propertyType;
    }

    public void setSquareMetersArea(int squareMetersArea) {
        this.squareMetersArea = squareMetersArea;
    }

    public void setTotalRooms(int totalRooms) {
        this.totalRooms = totalRooms;
    }

    public void setTotalBathrooms(int totalBathrooms) {
        this.totalBathrooms = totalBathrooms;
    }

    public void setPropertyStatus(PropertyStatus propertyStatus) {
        this.propertyStatus = propertyStatus;
    }

    public void setZone(CityZone zone) {
        this.zone = zone;
    }

    
}

