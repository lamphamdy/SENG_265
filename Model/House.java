package Model;

public class House extends Property{

    // Initializing attributes

    private String physicalAddress;
    private int constructionYear;
    private int totalFloors;

    // Constructor

    public House(String propertyID, PropertyType propertyType, 
    int squareMetersArea, int totalRooms, int totalBathrooms, 
    PropertyStatus propertyStatus, CityZone zone,
    PropertyOwner propertyOwner,  double price, String physicalAddress,
    int constructionYear,  int totalFloors) {

    super(propertyID, propertyType, squareMetersArea, totalRooms, 
    totalBathrooms, propertyStatus, zone, propertyOwner, price);

    this.physicalAddress = physicalAddress;
    this.constructionYear = constructionYear;
    this.totalFloors = totalFloors;

     }

     // Getters 

     public String getPhysicalAddress() {
        return this.physicalAddress;
     }

     public int getConstructionYear() {
        return this.constructionYear;
     }

     public int getTotalFloors() {
        return this.totalFloors;
     }

     // Setters

     public void setPhysicalAddress(String physicalAddress) {
        this.physicalAddress = physicalAddress;
     }

     public void setConstructionYear(int constructionYear) {
        this.constructionYear = constructionYear;
     }

     public void setTotalFloors(int totalFloors) {
        this.totalFloors = totalFloors;
     }

}
