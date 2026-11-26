package Model;

public abstract class Person {
    private String personId;
    private String firstName;
    private String lastName;
    private String primaryAddress;
    private String phoneNumber;
    private String emailAddress;

    //Create the Person constructor
    public Person (String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.primaryAddress = primaryAddress;
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
    }

    //need to access the private variables, so we need to create getters and setters for each variable
    public String getPersonId() {
        return personId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPrimaryAddress() {
        return primaryAddress;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    //change the value
    public void setPersonId(String personId) {
        if (getPersonId() == null){
            this.personId = personId;
        }
    }
}
