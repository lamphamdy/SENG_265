package Model;

import java.time.LocalDate;

public abstract class Agreement {

    // Initializing attributes

    private double companyFeePercentage;
    private String agreementID;
    private LocalDate creationDate;


    // Constructor

    public Agreement(double companyFeePercentage, String agreementID, LocalDate creationDate) {

        this.companyFeePercentage = companyFeePercentage;
        this.agreementID = agreementID;
        this.creationDate = creationDate;

    }

    // Getter functions

    public double getCompanyFeePercentage() {
        return this.companyFeePercentage;
    }

    public String getAgreementID() {
        return this.agreementID;
    }

    public LocalDate getCreationDate() {
        return this.creationDate;
    }

    // Setter functions

    public void setCompanyFeePercentage(double percentage) {
        this.companyFeePercentage = percentage;
    }

    public void setAgreementID(String ID) {
        this.agreementID = ID;
    }

    public void setcreationDate(LocalDate date) {
        this.creationDate = date;
    }
    
}

