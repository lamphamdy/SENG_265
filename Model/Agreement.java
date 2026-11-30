package Model;

import java.time.LocalDate;

public abstract class Agreement {

    // Initializing attributes

    private double companyFeePercentage;
    private String agreementID;
    private LocalDate creationDate;
    private Property property;


    // Constructor

    public Agreement(double companyFeePercentage, String agreementID, LocalDate creationDate) {

        setCompanyFeePercentage(companyFeePercentage);
        setAgreementID(agreementID);
        setcreationDate(creationDate);
        setProperty(property);

    }

    // Getter functions

    public double getCompanyFeePercentage() {
        return companyFeePercentage;
    }

    public String getAgreementID() {
        return agreementID;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public Property getProperty() {
        return property;
    }

    // Setter functions

    public void setCompanyFeePercentage(double percentage) {
        if (percentage < 0 || percentage > 1) {
            throw new IllegalArgumentException("Commission rate must between 0 and 1");
        }
        this.companyFeePercentage = percentage;
    }

    public void setAgreementID(String ID) {
        this.agreementID = ID;
    }

    public void setcreationDate(LocalDate date) {
        this.creationDate = date;
    }
    
    public void setProperty (Property property) {
        if (property == null) {
            throw new IllegalArgumentException("Agreement must be linked to a property");
        }
        this.property = property;
    }
}

