package Model;

import java.time.LocalDate;

public class SaleAgreement extends Agreement {

    // Initializing attributes

    private LocalDate saleDate;
    private double agreedSalePrice;
    private String deedTransferNumber;

    // Constructor

    public SaleAgreement(double companyFeePercentage,
        String agreementID, LocalDate creationDate,
        LocalDate saleDate, double agreedSalePrice,
        String deedTransferNumber) {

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

    public String getDeedTransferNumber() {
        return this.deedTransferNumber;
    }

    // Setters

    public void setSaleDate(LocalDate saleDate) {
        this.saleDate = saleDate;
    }

    public void setAgreedSalePrice(double agreedSalePrice) {
        this.agreedSalePrice = agreedSalePrice;
    }

    public void setDeedTransferNumber(String deedTransferNumber) {
        this.deedTransferNumber = deedTransferNumber;
    }
}