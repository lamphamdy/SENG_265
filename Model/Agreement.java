package Model;

import java.time.LocalDate;

public abstract class Agreement {

    private double companyFeePercentage;
    private String agreementID;
    private LocalDate creationDate;


    public Agreement(double companyFeePercentage, String agreementID, LocalDate creationDate) {

        this.companyFeePercentage = companyFeePercentage;
        this.agreementID = agreementID;
        this.creationDate = creationDate;

    }

}
