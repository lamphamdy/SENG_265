package Model;

public class Apartment extends Property{
    
    // Initializing attributes

    private int unitNumber;
    private int floorNumber;

    // Constructor

    public Apartment(String propertyID, PropertyType propertyType,
     int squareMetersArea, int totalRooms, int totalBathrooms, 
     PropertyStatus propertyStatus, CityZone zone, PropertyOwner propertyOwner,
      double price, int unitNumber, int floorNumber) {

        super(propertyID, propertyType, squareMetersArea, totalRooms,
        totalBathrooms, propertyStatus, zone, propertyOwner, price);
        
        this.unitNumber = unitNumber;
        this.floorNumber = floorNumber;

    }

    // Getters

    public int getUnitNumber() {
        return this.unitNumber;
    }

    public int getFloorNumber() {
        return this.floorNumber;
    }

    // Setters

    public void setUnitNumber(int unit) {
        this.unitNumber = unit;
    }

    public void setFloorNumber(int floor) {
        this.floorNumber = floor;
    }

}
