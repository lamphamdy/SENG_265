package Model;

public enum CityZone {
    URBAN (30, 0.1, 2), //City of Victoria rate
    SUBURBAN (29,0.08,1.5), //Saanich
    RURAL(0,0,0); //No rate data case

    private final double rentRatePerSqm;
    private final double managementFeePercentage;
    private final double maintenanceCost; 

    CityZone(double rentRatePerSqm, double managementFeePercentage, double maintenanceCost) {
        this.rentRatePerSqm = rentRatePerSqm;
        this.managementFeePercentage = managementFeePercentage;
        this.maintenanceCost = maintenanceCost;
    }

    //getters
    public double getRentRatePerSqm() {
        return rentRatePerSqm;
    }
    public double getManagementFeePercentage() {
        return managementFeePercentage;
    }
    public double getMaintenanceCost() {
        return maintenanceCost;
    }

    //check if zone has rent rate -> no rate data
    public boolean hasRateData() {
        return rentRatePerSqm > 0;
    }
}

