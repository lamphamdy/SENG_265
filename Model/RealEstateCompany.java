package Model;
import java.util.List; //List's come from Java libaries, so we need to import them
import java.util.ArrayList;

public class RealEstateCompany {
    private String name; //Composition must have a list inside main class
    private List<Person> persons;
    private List<Property> properties;
    private List<Building> buildings;
    private List<Agreement> agreements;
    private int nextPersonNumber = 1;

    public RealEstateCompany(String name, List<Person> persons, List<Property> properties, List<Building> buildings, List<Agreement> agreements) {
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
        //2.3: Check if the person is valid and if the person already exists
        if (!isPersonInputValid(person)) {
            return false;
        }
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

    private boolean isPersonInputValid (Person person) {
        if (person.getFirstName() == null || person.getFirstName().isEmpty()) {
            return false;
        }
        if (person.getLastName() == null || person.getLastName().isEmpty()) {
            return false;
        }
        if (person.getPrimaryAddress() == null || person.getPrimaryAddress().isEmpty()) {
            return false;
        }
        if (person.getPhoneNumber() == null || person.getPhoneNumber().isEmpty()) {
            return false;
        }
        if (person.getEmailAddress() == null || person.getEmailAddress().isEmpty()) {
            return false;
        } 
        if (person.getEmailAddress().contains("@") == false) {
            return false;
        }   
        if (person.getEmailAddress().contains(".") == false) {
            return false;
        }
        if (person.getEmailAddress().contains(" ") == true) {
            return false;
        }
        if (person.getPhoneNumber().length() != 10) {
            return false;
        }
        if (person.getPhoneNumber().matches("[0-9]+") == false) {
            return false;
        }
        return true;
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
        for (int i = 0; i < agreements.size(); i++) {
            if(agreements.get(i).getPropertyOwner().getPersonId().equals(personId) || agreements.get(i).getTenant().getPersonId().equals(personId)) {
                return true;
            }
        }

        //check every properties
        for (int i = 0; i < properties.size(); i++) {
            if(){}
        }
    }


    
}