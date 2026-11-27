package Model;
import java.util.List; //List's come from Java libaries, so we need to import them
import java.util.ArrayList;

public class RealEstateCompany {
    private String name; //Composition must have a list inside main class
    private List<Person> persons;
    private List<Property> properties;
    private List<Building> buildings;
    private List<Agreement> agreements;
    private int next = 1;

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
        if (isPersonExist(person.getEmailAddress())) {
            return false;
        }
        //2.7.1: generateId()
        String  id = generateId();

        //2.7.2: Give the ID to the person
        person.setPersonId(id);

        //2.7.3: Add Person to the type (Owner/Tenant)
        addToPersons(person);

        return true;
    }   

    private String generateId() {
        String id = String.format("P-%04d", next);
        next++;
        return id;
    }

    private void addToPersons(Person person){
        persons.add(person);
    }


}