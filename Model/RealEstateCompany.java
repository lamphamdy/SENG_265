package Model;
import java.util.List; //List's come from Java libaries, so we need to import them
import java.util.ArrayList;

public class RealEstateCompany {
    private String name; //Composition must have a list inside main class
    private List<Person> persons;
    private List<Property> properties;
    private List<Building> buildings;
    private List<Agreement> agreements;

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
            if (persons.get(i).getEmailAddress().equals(email)) {
                return true;
            }
        }
        return false;
    }
}