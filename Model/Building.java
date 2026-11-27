package Model;

import java.util.ArrayList;

public class Building {

    // Initializing attributes

    private String buildingName;
    private String buildingAddress;
    private String buildingID;
    private CityZone zone;
    private ArrayList<Apartment> apartments;

    // Constructor

    public Building(String buildingName, String buildingAddress, String buildingID, CityZone zone, ArrayList<Apartment> apartments) {
        this.buildingName = buildingName;
        this.buildingAddress = buildingAddress;
        this.buildingID = buildingID;
        this.zone = zone;
        this.apartments = apartments;
    }

    // Getters

    public String getBuildingName() {
        return this.buildingName;
    }

    public String getBuildingAddress() {
        return this.buildingAddress;
    }

    public String getbuildingID() {
        return this.buildingID;
    }

    public CityZone getZone() {
        return this.zone;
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

    public void setZone(CityZone zone) {
        this.zone = zone;
    }

    // functions for adding/removing apartments

    public void addApartment(Apartment apartment) {
        this.apartments.add(apartment);
        System.out.println("Apartment successfully added.");
    }
    
    public void removeApartment(Apartment apartment) { 
            boolean apartmentremoved = this.apartments.remove(apartment);
            
            if (apartmentremoved == false) {
                System.out.println("Apartment not found.");

            } else {
                System.out.println("Apartment removed.");
            }
    }

    
}     