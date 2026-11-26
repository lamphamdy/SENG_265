package Model;
import java.util.List; //List's come from Java libaries, so we need to import them
import java.util.ArrayList;

public class RealEstateCompany {
    private String name;
    private List<Person> persons;
    private List<Property> properties;
    private List<Agreement> agreements;

    public RealEstateCompany(String name, List<Person> persons, List<Property> properties, List<Agreement> agreements) {
        this.name = name;
        this.persons = persons;
        this.properties = properties;
        this.agreements = agreements;
    }
}