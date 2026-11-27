package Model;

public class Apartment {
    
    // Initializing attributes

    private int unitNumber;
    private int floorNumber;

    // Constructor

    public Apartment(int unitNumber, int floorNumber) {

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
