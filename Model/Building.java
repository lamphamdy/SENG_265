package Model;

import java.util.ArrayList;

public class Building extends Property{

    // Initializing attributes

    private String buildingName;
    private String buildingAddress;
    private String buildingID;
    private ArrayList<Apartment> apartments;

    // Constructor

    public Building(String propertyID, PropertyType propertyType, 
    int squareMetersArea, int totalRooms, int totalBathrooms, 
    PropertyStatus propertyStatus, CityZone zone, PropertyOwner propertyOwner,
    double price, String buildingName, String buildingAddress, 
    String buildingID, ArrayList<Apartment> apartments) {

        super(propertyID, propertyType, squareMetersArea, totalRooms,
        totalBathrooms, propertyStatus, zone, propertyOwner, price);

        this.buildingName = buildingName;
        this.buildingAddress = buildingAddress;
        this.buildingID = buildingID;
        this.apartments = apartments;
    }

    // Getters

    public String getBuildingName() {
        return this.buildingName;
    }

    public String getBuildingAddress() {
        return this.buildingAddress;
    }

    public String getBuildingID() {
        return this.buildingID;
    }


    public ArrayList<Apartment> getApartments() {
        return this.apartments;
    }

    // Setters 

    public void setBuildingName(String name) {
        this.buildingName = name;
    }

    public void setBuildingAddress(String name) {
        this.buildingAddress = name;
    }

    public void setBuildingID(String ID) {
        this.buildingID = ID;
    }

}     