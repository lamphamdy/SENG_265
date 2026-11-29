package Model;
import java.util.ArrayList; //List's come from Java libaries, so we need to import them
import java.util.Comparator;
import java.util.List;
import java.time.LocalDate;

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
        RentalAgreement rental = new RentalAgreement(companyFeePercentage, generateAgreementId(), LocalDate.now(), tenant, property.getPropertyOwner(), startDate, endDate, monthlyRent, deposit, frequency);

        agreements.add(rental);
        property.setPropertyStatus(PropertyStatus.RENTED);

        return rental;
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


    
}



