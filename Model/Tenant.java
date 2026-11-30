package Model;

public class Tenant extends Person{
    private EmploymentStatus employmentStatus;
    private int creditRatingScore;
    private String emergencyContact;

    public Tenant(String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, EmploymentStatus employmentStatus, int creditRatingScore, String emergencyContact) {
        super(firstName, lastName, primaryAddress, phoneNumber, emailAddress);
        this.employmentStatus = employmentStatus;
        this.creditRatingScore = creditRatingScore;
        this.emergencyContact = emergencyContact;
    }

    //GETTER
    //set up getters for new variables
    public EmploymentStatus getEmploymentStatus() {
        return employmentStatus;
    }
    
    public int getCreditRatingScore() {
        return creditRatingScore;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    //SETTER
    public void setEmploymentStatus (EmploymentStatus employmentStatus){
        if (employmentStatus == null) {
            throw new IllegalArgumentException("Employment status required");
        }
        this.employmentStatus = employmentStatus;
    }

    public void setCreditRatingScore (int creditRatingScore) {
        if (creditRatingScore < 300 && creditRatingScore > 900) {
            throw new IllegalArgumentException("Credit score must between 300 and 900");
        }
        this.creditRatingScore = creditRatingScore;
    }

    public void setEmergencyContact (String emergencyContact) {
        if (emergencyContact == null || emergencyContact.isBlank() || !emergencyContact.matches(".*[0-9]{10}.*")) {
            throw new IllegalArgumentException("Emergency contact must include a 10-digit phoen number");
        }
        this.emergencyContact = emergencyContact;
    }
}
