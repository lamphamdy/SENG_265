package Model;

public class RentEstimate {
    private double suggestedRent;
    private double managementFee;
    private double maintenanceCost;

    public RentEstimate(double suggestedRent, double managementFee, double maintenanceCost) {
        this.suggestedRent = suggestedRent;
        this.managementFee = managementFee;
        this.maintenanceCost = maintenanceCost;
    }
    //getter
    public double getSuggestedRent() {
        return suggestedRent;
    }

    public double getManagementFee() {
        return managementFee;
    }

    public double getMaintenanceCost() {
        return maintenanceCost;
    }

    public double getLowRent() {
        return suggestedRent * 0.9; //10% below
    }
    public double getHighRent() {
        return suggestedRent * 1.1; //10% above
    }

    public double getOwnerNetIncome() {
        return suggestedRent - managementFee - maintenanceCost;
    }

}
