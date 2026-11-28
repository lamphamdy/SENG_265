package Model;
import java.util.ArrayList; //List's come from Java libaries, so we need to import them
import java.util.List;

public class RealEstateCompany {
    private String name; //Composition must have a list inside main class
    private List<Person> persons;
    private List<Property> properties;
    private List<Building> buildings;
    private List<Agreement> agreements;
    private int nextPersonNumber = 1;

    public RealEstateCompany(String name) {
        this.name = name;
        this.persons = new ArrayList<>(); // Create a new ArrayList to avoid external modification
        this.properties = new ArrayList<>();
        this.buildings = new ArrayList<>();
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

    //FR-09:
    //find person and return the person information
    private Person findPerson (String personId) {
        for (int i = 0; i < persons.size(); i++) {
            if (persons.get(i).getPersonId().equals(personId)) {
                return persons.get(i);
            }
        }
        return null;
    }
    
    //check if the person is link to any agreement/properties
    private boolean isPersonLinked (String personId) {
        //check every agreement
        // for (int i = 0; i < agreements.size(); i++) {
        //     if(Agreements.get(i).getPropertyOwner().getPersonId().equals(personId) || agreements.get(i).getTenant().getPersonId().equals(personId)) {
        //         return true;
        //     }
        //check every properties
        // for (int i = 0; i < properties.size(); i++) {
        //     if(){}
        //     return false;
        // }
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

        if (isPersonExist(person.getEmailAddress())) {
            return false;
        }
        persons.remove(person);
        return true;
    }

    // register apartment

    public void registerApartment(Apartment apartment, String buildingID) {

        for (int i = 0; i < properties.size(); i++) {

            if(properties.get(i) instanceof Building) {

                Building building = (Building) properties.get(i);

               if (building.getBuildingID().equals(buildingID)) {

                    building.getApartments().add(apartment);
                    properties.add(apartment);
                    System.out.println("Apartment Added");
                    return;
                }
            }
        }    
    }

    public void registerHouse(House house) {

        properties.add(house);
        System.out.println("House Added");
    }
}