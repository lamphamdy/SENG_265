package Model;

import java.time.LocalDate;

public class RentalAgreement extends Agreement {
    private Tenant tenant;
    private PropertyOwner propertyOwner;
    private LocalDate contractStartDate;
    private LocalDate contractEndDate;
    private double agreedMonthlyRent;
    private double securityDepositAmount;
    private PaymentFrequency paymentFrequency;

    public RentalAgreement (double companyFeePercentage, String agreementID, LocalDate creationDate,
                            Tenant tenant, PropertyOwner propertyOwner, LocalDate contractStartDate,
                            LocalDate contractEndDate, double agreedMonthlyRent, double securityDepositAmount,
                            PaymentFrequency paymentFrequency) {
        super(companyFeePercentage, agreementID, creationDate);
        setTenant(tenant);
        setPropertyOwner(propertyOwner);
        setContractStartDate(contractStartDate);
        setContractEndDate(contractEndDate);
        if (contractEndDate.isBefore(contractStartDate)) {
            throw new IllegalArgumentException("End date can't be before start date");
        }
        setAgreedMonthlyRent(agreedMonthlyRent);
        setSecurityDepositAmount(securityDepositAmount);
        setPaymentFrequency(paymentFrequency);
    }
    
    //getters
    public Tenant getTenant() {
        return tenant;
    }

    public PropertyOwner getPropertyOwner() {
        return propertyOwner;
    }

    public LocalDate getContractStartDate() {
        return contractStartDate;
    }

    public LocalDate getContractEndDate() {
        return contractEndDate;
    }

    public double getAgreedMonthlyRent() {
        return agreedMonthlyRent;
    }

    public double getSecurityDepositAmount() {
        return securityDepositAmount;
    }

    public PaymentFrequency getPaymentFrequency() {
        return paymentFrequency;
    }

    //for FR -03
    //get commission amount
    public double getCommission() {
        return agreedMonthlyRent * getCompanyFeePercentage();
    }
    
    //get Owner net amount
    public double getOwnerNetAmount() {
        return agreedMonthlyRent - getCommission();
    }

    //setters
    public void setTenant(Tenant tenant) {
        if (tenant == null) {
            throw new IllegalArgumentException("Tenant can't be empty");
        }
        this.tenant = tenant;
    }

    public void setPropertyOwner(PropertyOwner propertyOwner) {
        if (propertyOwner == null) {
            throw new IllegalArgumentException("PropertyOwner can't be empty");
        }
        this.propertyOwner = propertyOwner;
    }

    public void setContractStartDate(LocalDate contractStartDate) {
        if (contractStartDate == null) {
            throw new IllegalArgumentException("Contract start date can't be empty");
        }
        this.contractStartDate = contractStartDate;
    }

    public void setContractEndDate(LocalDate contractEndDate) {
        if (contractEndDate == null) {
            throw new IllegalArgumentException("Contract end date can't be empty");
        }
        this.contractEndDate = contractEndDate;
    }

    public void setAgreedMonthlyRent(double agreedMonthlyRent) {
        if (agreedMonthlyRent <= 0) {
            throw new IllegalArgumentException("Agreed monthly rent must be greater than 0");
        }
        this.agreedMonthlyRent = agreedMonthlyRent;
    }

    public void setSecurityDepositAmount(double securityDepositAmount) {
        if (securityDepositAmount < 0) {
            throw new IllegalArgumentException("Security deposit amount can't be negative");
        }
        this.securityDepositAmount = securityDepositAmount;
    }

    public void setPaymentFrequency(PaymentFrequency paymentFrequency) {
        if (paymentFrequency == null) {
            throw new IllegalArgumentException("Payment Frequency can't be empty");
        }
        this.paymentFrequency = paymentFrequency;
    }

    //check if the agreement are still valid today
    public boolean isActive() {
        LocalDate today = LocalDate.now();
        if (today.isBefore(contractStartDate) || today.isAfter(contractEndDate)) {
            return false;
        }
        return true;
    }
    
}
