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
    private double price;

    // constructor

    public Property(String propertyID, PropertyType propertyType, 
    int squareMetersArea, int totalRooms, int totalBathrooms, 
    PropertyStatus propertyStatus, CityZone zone, PropertyOwner propertyOwner,
     double price) {
        this.propertyID = propertyID;
        this.propertyType = propertyType;
        this.squareMetersArea = squareMetersArea;
        this.totalRooms = totalRooms;
        this.totalBathrooms = totalBathrooms;
        this.propertyStatus = propertyStatus;
        this.zone = zone;
        this.propertyOwner = propertyOwner;
        this.price = price;

    }
    
    // getter functions

    public String getPropertyId() {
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

    public PropertyOwner getPropertyOwner() {
        return this.propertyOwner;
    }

    public double getPrice() {
        return this.price;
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

    public void setPropertyOwner(PropertyOwner propertyOwner) {
        this.propertyOwner = propertyOwner;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }

    //checking if the property match the filter
    public boolean isFiltersMatch(SearchFilter filter) {
        if(filter.getZone() != null && filter.getZone() != getZone()) {
            return false;
        }

        if (filter.getMinPrice() > getPrice() || filter.getMaxPrice() < getPrice()) {
            return false;
        }

        if(filter.getStatus() != null && filter.getStatus() != getPropertyStatus()) {
            return false;
        }

        if(filter.getType() != null && filter.getType() != getPropertyType()) {
            return false;
        }

        return true;
    }
}

