package Model;

public class PropertyOwner extends Person {
    private String bankAccountNo;
    private String taxId;
    private PayoutMethod preferredPayoutMethod;
    private double commissionAgreementRate;

    public PropertyOwner(String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, String bankAccountNo, String taxId, PayoutMethod preferredPayoutMethod, double commissionAgreementRate) {
        super(firstName, lastName, primaryAddress, phoneNumber, emailAddress);
        setBankAccountNo(bankAccountNo);
        setTaxId(taxId);
        setPreferredPayoutMethod(preferredPayoutMethod);
        setCommissionAgreementRate(commissionAgreementRate);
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

    public double getCommissionAgreementRate() {
        return commissionAgreementRate;
    }

    //setters
    public void setBankAccountNo(String bankAccountNo) {
        if (bankAccountNo == null || bankAccountNo.isBlank() || !bankAccountNo.matches("[0-9]+")){
            throw new IllegalArgumentException("Bank account number must contain digits only");
        };
        this.bankAccountNo = bankAccountNo;
    }

    public void setPreferredPayoutMethod(PayoutMethod preferredPayoutMethod) {
        if (preferredPayoutMethod == null) {
            throw new IllegalArgumentException("Payout method required");
        }
        this.preferredPayoutMethod = preferredPayoutMethod;
    }

    public void setCommissionAgreementRate(double commissionAgreementRate) {
        if (commissionAgreementRate < 0 || commissionAgreementRate > 1) {
            throw new IllegalArgumentException("Commission rate must be between 0 and 1");
        }
        this.commissionAgreementRate = commissionAgreementRate;
    }

    public void setTaxId (String taxId) {
        if (taxId == null || taxId.isBlank()) {
            throw new IllegalArgumentException("Tax ID can't be empty");
        }
        this.taxId = taxId;
    }
}
