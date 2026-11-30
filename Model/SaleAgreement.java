package Model;

import java.time.LocalDate;

public class SaleAgreement extends Agreement {

    // Initializing attributes

    private LocalDate saleDate;
    private double agreedSalePrice;
    private int deedTransferNumber;

    // Constructor

    public SaleAgreement(double companyFeePercentage,
        String agreementID, LocalDate creationDate,
        LocalDate saleDate, double agreedSalePrice,
        int deedTransferNumber) {

        super(companyFeePercentage, agreementID, creationDate);

        this.saleDate = saleDate;
        this.agreedSalePrice = agreedSalePrice;
        this.deedTransferNumber = deedTransferNumber;
    }

    // Getters

    public LocalDate getSaleDate() {
        return this.saleDate;
    }

    public double getAgreedSalePrice() {
        return this.agreedSalePrice;
    }

    public int getDeedTransferNumber() {
        return this.deedTransferNumber;
    }

    // Setters

    public void setSaleDate(LocalDate saleDate) {
        this.saleDate = saleDate;
    }

    public void setAgreedSalePrice(double agreedSalePrice) {
        this.agreedSalePrice = agreedSalePrice;
    }

    public void setDeedTransferNumber(int deedTransferNumber) {
        this.deedTransferNumber = deedTransferNumber;
    }

    // Calculate company commission

    public double getCommission() {
        return agreedSalePrice * getCompanyFeePercentage();
    }

    // Calculate seller's net amount

    public double getOwnerNetAmount() {
        return agreedSalePrice - getCommission();
    }
}
