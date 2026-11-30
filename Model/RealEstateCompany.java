package Model;
import java.time.LocalDate; //List's come from Java libaries, so we need to import them
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;;

public class RealEstateCompany {
    private String name; //Composition must have a list inside main class
    private List<Person> persons;
    private List<Property> properties;
    private List<Agreement> agreements;
    private int nextPersonNumber = 1;
    private int nextAgreementNumber = 1;

    public RealEstateCompany(String name) {
        this.name = name;
        this.persons = new ArrayList<>(); // Create a new ArrayList to avoid external modification
        this.properties = new ArrayList<>();
        this.agreements = new ArrayList<>();
    }

    public boolean isPersonExist (String email) {
        //check for every person, if email is equal to the email of an existing person -> return yes
        for (int i = 0; i < persons.size(); i++) {
            if (persons.get(i).getEmailAddress().equalsIgnoreCase(email)) { //make sure Ja@gmail.com and ja@gmail.com is the same
                return true;
            }
        }
        return false;
    }

    //2.7: register a person
    public boolean registerPerson (Person person) {
        //2.3: Check if the person already exists
        if (isPersonExist(person.getEmailAddress())) {
            return false;
        }

        //2.7.1: generateId()
        String  id = generateId();

        //2.7.2: Give the ID to the person
        person.setPersonId(id);

        //2.7.3: Adding the person to the list of persons (both property owners and tenants)
        addToPersons(person);

        return true;
    }   

    private String generateId() {
        String id = String.format("P-%04d", nextPersonNumber);
        nextPersonNumber++;
        return id;
    }

    private void addToPersons(Person person){
        persons.add(person);
    }

    public List<Person> getPersons() {
        return List.copyOf(persons);
    }

    //FR-08:
    //find person and return the person information
    public Person findPerson (String personId) {
        for (int i = 0; i < persons.size(); i++) {
            if (persons.get(i).getPersonId().equals(personId)) {
                return persons.get(i);
            }
        }
        return null;
    }
    
    //check if the person is link to any agreement/properties
    private boolean isPersonLinked (Person person) {
        //check properties related
        if (person instanceof PropertyOwner) {
            for (Property p : properties) {
                if (p.getPropertyOwner() == person) {
                    return true;
                }
            }
        }
        //check agreement (can be tenant or owner) 
        for (Agreement a : agreements) {
            if (a instanceof RentalAgreement) {
                RentalAgreement r = (RentalAgreement) a; //switch to type rental agreement
                if (r.isActive() && (r.getTenant() == person || r.getPropertyOwner() == person)) { //check if the agreement is still active and if the person is in it
                    return true;
                }
            }
        }
        return false;
        }

    
    //update Person
    public boolean updatePerson (String personId, String newPhoneNumber, String newEmailAddress, String newPrimaryAddress) {
        //check if person exist
        Person person = findPerson(personId);
        if (person == null) {
            return false;
        }
        //make sure the email address is not used already
        if (newEmailAddress != null && isPersonExist(newEmailAddress) && !newEmailAddress.equalsIgnoreCase(person.getEmailAddress())) {
            return false;
        } 

        //update: make sure the change is not null (change can't be null!)
        if (newPhoneNumber != null) {
            person.setPhoneNumber(newPhoneNumber);
        }
        if (newEmailAddress != null){
            person.setEmailAddress(newEmailAddress);
        }
        if (newPrimaryAddress != null) {
            person.setPrimaryAddress(newPrimaryAddress);
        }

        return true;
    }

    //delete person
    public boolean deletePerson (String personId) {
        //check if the person exist
        Person person = findPerson(personId);
        if (person == null) {
            return false;
        }
        //check if the person is linked to any agreement/properties
        if (isPersonLinked(person)) {
            return false;
        }
        persons.remove(person);
        return true;
    }


    /*

    FR - 02
    THE FOLLOWING FUNCTIONS ARE FOR REGISTERING/REMOVING APARTMENTS

    registerApartment:
        - Searches through arraylist of properties
        - Checks if it is a building
        - If the building IDs match then register the apartment in that building
        - Add the apartment to the arraylist of properties

    removeApartment:
        - Searches through arraylist of properties
        - Checks if it is a building
        - If the building IDs match then remove the apartment from building
        - Remove the apartment from the arraylist of properties

    */

    // register apartment

    public void registerApartment(Apartment apartment, String buildingID) {

        for (int i = 0; i < properties.size(); i++) {

            if(properties.get(i) instanceof Building) {

                Building building = (Building) properties.get(i);

               if (building.getBuildingID().equals(buildingID)) {

                    building.getApartments().add(apartment);
                    properties.add(apartment);
                    return;
                }
            }
        }    
    }
    
    // remove apartment

    public void removeApartment(Apartment apartment, String buildingID) {
        
        for (int i = 0; i < properties.size(); i++) {

            if (properties.get(i) instanceof Building) {

                Building building = (Building) properties.get(i);

                if (building.getBuildingID().equals(buildingID)) {

                    if (building.getApartments().remove(apartment)) {
                         properties.remove(apartment);
                        
                    }

                    return;
                }
            }
        }
    }


    /*
    THE FOLLOWING FUNCTIONS ARE FOR REGISTERING/REMOVING HOUSES:

    registerHouse:
        - adds it directly to the properties arraylist.

    removeHouse:
        - removes house from the properties arraylist.
    */

    // register house

    public void registerHouse(House house) {
        properties.add(house);
    }

    //remove house

    public void removeHouse(House house) {
        properties.remove(house);
    }

    /*

    THE FOLLOWING FUNCTIONS ARE FOR REGISTERING/REMOVING BUILDINGS:

    registerBuiding:
        - adds it directly to the properties arraylist.

    removeBuilding:
        - first removes all buildings apartments from the properties arraylist.
        - then removes the building from the properties arraylist.

    */
    
    // register building

    public void registerBuilding(Building building) {
        properties.add(building);
    }

    //remove building

    public void removeBuilding(Building building) {

        for (int i = 0; i < building.getApartments().size(); i++) {

            properties.remove(building.getApartments().get(i));
        }

        properties.remove(building);

        }
    
    //find Property by looking at Property ID
    public Property findProperty (String propertyId) {
        for (Property p : properties) {
            if (p.getPropertyId().equals(propertyId)) {
                return p;
            }
        }
        return null;
    }
    //list all properties
    public List<Property> getProperties() {
        return List.copyOf(properties);
    }
    
    //generate agreement id
    private String generateAgreementId() {
        String id = String.format("A-%04d", nextAgreementNumber);
        nextAgreementNumber++;
        return id;
    }

    //FR-03: Rent an available property to a tenant
    public RentalAgreement rentProperty(String propertyId, String tenantId, LocalDate startDate, LocalDate endDate,
                                         double monthlyRent, double deposit, PaymentFrequency frequency, double companyFeePercentage) {
        Property property = findProperty(propertyId);
        if (property == null) {
            throw new IllegalArgumentException("Property not found");
        }
        if (property instanceof Building) {
            throw new IllegalArgumentException("A building cannot be rented");
        }

        //make sure it is available and offered for rent
        if (property.getPropertyType() != PropertyType.FOR_RENT) {
            throw new IllegalArgumentException("This property is not offered for rent");
        }

        if (property.getPropertyStatus() != PropertyStatus.AVAILABLE) {
            throw new IllegalArgumentException("This property is not available");
        }

        //Check if person exits and is a tenant
        Person person = findPerson(tenantId);
        if (person == null) {
            throw new IllegalArgumentException("Tenant does not exist");
        }
        if (!(person instanceof Tenant)) {
            throw new IllegalArgumentException("This person is not a tenant");
        }
        Tenant tenant = (Tenant) person; // switch type to person

        //Create the agreement
        RentalAgreement rental = new RentalAgreement(companyFeePercentage, generateAgreementId(), LocalDate.now(), 
        tenant, property.getPropertyOwner(), startDate, endDate, monthlyRent, deposit, frequency);

        rental.setProperty(property);
        agreements.add(rental);
        property.setPropertyStatus(PropertyStatus.RENTED);

        return rental;
    }

    // FR-04: Sell a property

public SaleAgreement sellProperty(String propertyID, String sellerID, String buyerID, double salePrice, int deedTransferNumber)  {

    Property property = findProperty(propertyID);

    //Checks if property exists
    if (property == null) {
        throw new IllegalArgumentException("Property not found");
    }

    // Checking if property is available
    if (property.getPropertyStatus() != PropertyStatus.AVAILABLE) {
        throw new IllegalArgumentException("Property is not available");
    }

    //checking id property is for sale
    if (property.getPropertyType() != PropertyType.FOR_SALE) {
        throw new IllegalArgumentException("Property is not for sale");
    }


    // establishing buyer and sellers
    Person seller = findPerson(sellerID);
    Person buyer = findPerson(buyerID);

    //Checking if seller owns the property
    if (seller == null || seller != property.getPropertyOwner()) {
        throw new IllegalArgumentException("Seller is not the property owner");
    }
    //Checking if buyer is registered
    if (buyer == null) {
        throw new IllegalArgumentException("Buyer is not registered");
    }
    // Checking if buyer is a Property Owner
    if (!(buyer instanceof PropertyOwner)) {
        throw new IllegalArgumentException("Buyer must register as a property owner before sale.");
    }
    // Checking if sale price is a valid number
    if (!Double.isFinite(salePrice) || salePrice <= 0) {
        throw new IllegalArgumentException("Invalid sale price");
    }
    // Check if deed transfer number is valid
    if (deedTransferNumber <= 0) {
        throw new IllegalArgumentException("deed transfer number is required");
        }
  

    // establishing new and old owners
    PropertyOwner newOwner = (PropertyOwner) buyer;
    PropertyOwner oldOwner = property.getPropertyOwner();

    // creating sale agreement
    SaleAgreement sale = new SaleAgreement(oldOwner.getCommissionAgreementRate(), generateAgreementId(), LocalDate.now(), 
    LocalDate.now(), salePrice, deedTransferNumber);

    // Register sale agreement
    sale.setProperty(property);
    agreements.add(sale);

    // set buyer to new property owner, set property status to sold, set price to salPrice
    property.setPropertyOwner(newOwner);
    property.setPropertyStatus(PropertyStatus.SOLD);
    property.setPrice(salePrice);

    return sale;

   // make sure to add a section in the CLI for stating the commission and sellerNetAmount

}
    //FR-06 REPORT TRANSACTION PERIOD
    public ArrayList<Agreement> reportTransactions(LocalDate startDate, LocalDate endDate, 
    boolean includeRentals, boolean includeSales) {


        // throw illegalargumentexception if startdate is after enddate
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Invalid date range");
        }

        // initialize new array with valid transactions
        ArrayList<Agreement> transactions = new ArrayList<>();

        // iterating through all the agreements
        for (int i = 0; i < agreements.size(); i++) {

            // date of current iteration of agreement
            LocalDate transactionDate = agreements.get(i).getCreationDate();

            // checking if current transaction date is within the boundary
            if (transactionDate.isBefore(startDate) || transactionDate.isAfter(endDate)) {
                continue;
            }

            // add rental agreement if includeRentals is true
            if (includeRentals && agreements.get(i) instanceof RentalAgreement) {
                transactions.add(agreements.get(i));
            }
            // add sale agreement if includeSales is true
            if (includeSales && agreements.get(i) instanceof SaleAgreement) {
                transactions.add(agreements.get(i));
            }
                //make sure to add a section in the CLI for if the list has a length of zero
        }
        
        return transactions;
    }

    //FR-05: search properties using a filter
    public List<Property> searchProperty (SearchFilter filter) {
        List<Property> results = new ArrayList<>();

        for (Property p : properties) {
            if (p instanceof Building) {
                continue; //Buildings cant be rented or sold -> MOVE ON
            }
            if (p.isFiltersMatch(filter)) { //2.3.1: each property checks itself (in our FR-01 diagram)
                results.add(p); //2.3.3: add to the results
            }
        }
        sortProperties(results, filter.getSortBy()); //2.3.4
        return results;
    }   
    //2.3.4: sort the filtered results
    private void sortProperties (List<Property> results, SortOption sortBy) {
        if (sortBy == null) {
            return;
        }
        if (sortBy == SortOption.PRICE) {
            results.sort(Comparator.comparingDouble(Property::getPrice));
        } else if (sortBy == SortOption.ZONE) {
            results.sort(Comparator.comparing(Property::getZone));
        } else if (sortBy == SortOption.AVAILABILITY) {
            results.sort(Comparator.comparing(Property::getPropertyStatus));
        }
    }

    //FR-07: estimate rent and management amounts for property
    public RentEstimate estimateRent (String propertyId) {
        Property property = findProperty(propertyId);
        if (property == null) {
            throw new IllegalArgumentException("Property not found");
        }
        if (property instanceof Building) {
            throw new IllegalArgumentException("Estimation are for houses and apartments, not buildings");
        }
        
        CityZone zone = property.getZone();
        if(!zone.hasRateData()) {
            throw new IllegalArgumentException("This zone has no rate data");
        }
        double area = property.getSquareMetersArea();
        if (area <= 0) {
            throw new IllegalArgumentException("Property area must be positive");
        }
        double suggestedRent = area * zone.getRentRatePerSqm();
        double managementFee = suggestedRent * zone.getManagementFeePercentage();
        double maintenanceCost = area * zone.getMaintenanceCost();

        return new RentEstimate(suggestedRent, managementFee, maintenanceCost);
    }

    // FR-09: Modify a property
    public void modifyProperty(String propertyID, Integer area, Integer rooms, Integer bathrooms, CityZone zone, Double price) {

    Property property = findProperty(propertyID);

    // Check if property exists
    if (property == null) {
        throw new IllegalArgumentException("Property not found");
    }

    // Check if property is rented or sold
    if (property.getPropertyStatus() == PropertyStatus.RENTED ||
        property.getPropertyStatus() == PropertyStatus.SOLD) {
        throw new IllegalArgumentException("Property is already rented or sold");
    }

    // validating area
    if (area != null && area <= 0) {
        throw new IllegalArgumentException("Area must be positive");
    }

    // validating number of rooms
    if (rooms != null && rooms < 0) {
        throw new IllegalArgumentException("Invalid number of rooms");
    }

    //validating number of bathroom
    if (bathrooms != null && bathrooms < 0) {
        throw new IllegalArgumentException("Invalid number of bathrooms");
    }

    // validating price
    if (price != null && (!Double.isFinite(price) || price <= 0)) {
        throw new IllegalArgumentException("Invalid price");
    }

    // modifying non-null values
    if (area != null) {
        property.setSquareMetersArea(area);
    }

    if (rooms != null) {
        property.setTotalRooms(rooms);
    }

    if (bathrooms != null) {
        property.setTotalBathrooms(bathrooms);
    }

    if (zone != null) {
        property.setZone(zone);
    }

    if (price != null) {
        property.setPrice(price);
    }
}
    
    // FR-09: Delete a property
    public void deleteProperty(String propertyID) {

    Property property = findProperty(propertyID);

    // Check if property exists
    if (property == null) {
        throw new IllegalArgumentException("Property not found");
    }

    // Check if property is rented or sold
    if (property.getPropertyStatus() == PropertyStatus.RENTED ||
        property.getPropertyStatus() == PropertyStatus.SOLD) {

        throw new IllegalArgumentException("Property is being rented or has been sold");
    }

    // Delete a house
    if (property instanceof House) {

        House house = (House) property;
        removeHouse(house);

    // Delete an apartment
    } else if (property instanceof Apartment) {

        Apartment apartment = (Apartment) property;

        // remove apartment from building
        for (int i = 0; i < properties.size(); i++) {

            if (properties.get(i) instanceof Building) {

                Building building = (Building) properties.get(i);

                // if current iteration of apartment in building equals the apartment, remove it
                if (building.getApartments().contains(apartment)) {

                    removeApartment(apartment, building.getBuildingID());
                    return;
                }
            }
        }
        // throw error if apartment not found
        throw new IllegalArgumentException("Apartment building not found");

    // Delete a building
    } else if (property instanceof Building) {

        Building building = (Building) property;

        // Check if any apartments are rented or sold
        for (int i = 0; i < building.getApartments().size(); i++) {

            Apartment apartment = building.getApartments().get(i);

            if (apartment.getPropertyStatus() == PropertyStatus.RENTED ||
                apartment.getPropertyStatus() == PropertyStatus.SOLD) {

                //if any of the apartments in the building are being rented or sold, throw exception
                throw new IllegalArgumentException("Apartments inside building are either being rented or sold");
            }
        }

        removeBuilding(building);
    }
}
}



