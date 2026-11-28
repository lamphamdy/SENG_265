package Model;

public class PropertyOwner extends Person {
    private String bankAccountNo;
    private String taxId;
    private PayoutMethod preferredPayoutMethod;
    private double commissionAgreementRate;

    public PropertyOwner(String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, String bankAccountNo, String taxId, PayoutMethod preferredPayoutMethod, double commissionAgreementRate) {
        super(firstName, lastName, primaryAddress, phoneNumber, emailAddress);
        this.bankAccountNo = bankAccountNo;
        this.taxId = taxId;
        this.preferredPayoutMethod = preferredPayoutMethod;
        this.commissionAgreementRate = commissionAgreementRate;
    }

    //SETTER AND GETTER 
    //set up getters for the new variables
    public String getBankAccountNo() {
        return bankAccountNo;

    }

    public String getTaxId() {
        return taxId;
    }

    public PayoutMethod getPreferredPayoutMethod() {
        return preferredPayoutMethod;
    }

    public double getComissionAgreementRate() {
        return commissionAgreementRate;
    }

    //setters
    public void setBankAccountNo(String bankAccountNo) {
        this.bankAccountNo = bankAccountNo;
    }

    public void setPreferredPayoutMethod(PayoutMethod preferredPayoutMethod) {
        this.preferredPayoutMethod = preferredPayoutMethod;
    }
}
