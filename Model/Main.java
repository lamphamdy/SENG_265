package Model;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner input = new Scanner(System.in);
    private static RealEstateCompany company = new RealEstateCompany("Real Estate Company");

    public static void main(String[] args) {
        loadData();

        boolean running = true;
        while (running) {
            System.out.println("\n=== Real Estate System ===");
            System.out.println("1. Register client");
            System.out.println("2. List clients");
            System.out.println("3. Update client");
            System.out.println("4. Delete client");
            System.out.println("5. Rent a property");
            System.out.println("6. List all properties");
            System.out.println("7. Search for properties");
            System.out.println("8. Estimate rent based on city zone");
            System.out.println("9. Register a property");
            System.out.println("10. Sell a property");
            System.out.println("11. Report Transaction Period");
            System.out.println("12. Modify a property");
            System.out.println("13. Delete a property");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            
            String choice = input.nextLine();

            switch (choice) {
                case "1": registerClient(); break; 
                case "2": listClient(); break; 
                case "3": updateClient(); break; 
                case "4": deleteClient(); break; 
                case "5": rentProperty(); break;
                case "6": listProperties(); break;
                case "7": searchProperties(); break;
                case "8": rentEstimation(); break;
                case "9": registerProperty(); break;
                case "10": sellProperty(); break;
                case "11": reportTransactions(); break;
                case "12": modifyProperty(); break;
                case "13": deleteProperty(); break;
                case "0": running = false; break; 
                default: System.out.println("Invalid option. Please choose a number from the menu.");
            }
        }
    }

 private static void loadData() {

    // Register property owners
    company.registerPerson(new PropertyOwner("John", "Doe", "1234 Street Street",
        "6041111111", "johndoe@gmail.com", "11111111",
        "1234", PayoutMethod.E_TRANSFER, 0.10));

    company.registerPerson(new PropertyOwner("Jane", "Doe", " 4321 Avenue Avenue",
        "6042222222", "janedoe@gmail.com", "22222222",
        "4321", PayoutMethod.E_TRANSFER, 0.10));

    // Register tenants
    company.registerPerson(new Tenant("Bob", "Joe", "5678 Road Road",
        "6043333333", "bobjoe@gmail.com",
        EmploymentStatus.EMPLOYED, 750, "Joe Smith 6048888888"));

    company.registerPerson(new Tenant("Joe", "Bob", "8765 Court Court",
        "6034444444", "joebob@gmail.com",
        EmploymentStatus.STUDENT, 700, "Bob Smith 6047777777"));

    // Retrieve property owners
    PropertyOwner john = (PropertyOwner) company.findPerson("P-0001");
    PropertyOwner jane = (PropertyOwner) company.findPerson("P-0002");

    // Register houses
    company.registerHouse(new House("H-001", PropertyType.FOR_RENT,120, 4, 2, PropertyStatus.AVAILABLE, 
    CityZone.URBAN, john, 2500, "123 Fortnite Avenue", 2005, 2));

    company.registerHouse(new House("H-002", PropertyType.FOR_SALE, 200, 5, 3, PropertyStatus.AVAILABLE,
     CityZone.SUBURBAN, jane, 600000, "566 Sigma Street", 2010, 2));

    company.registerHouse(new House("H-003", PropertyType.FOR_RENT, 80, 3, 1, PropertyStatus.AVAILABLE, 
    CityZone.RURAL, john, 1500, "888 Battle Royale Road", 1990, 1));

    // Register buildings
    company.registerBuilding(new Building("B-001", PropertyType.FOR_RENT,500, 10, 4, PropertyStatus.AVAILABLE, 
    CityZone.URBAN, john, 1000000, "Bob Apartments", "422 Epic Gamer Street", "BL-001",
     new ArrayList<Apartment>()));

    company.registerBuilding(new Building("B-002", PropertyType.FOR_SALE, 600, 12, 6, PropertyStatus.AVAILABLE, 
    CityZone.SUBURBAN, jane, 1500000, "Joe Apartments", "049 Ubisoft Grove", "BL-002", 
    new ArrayList<Apartment>()));

    // Register apartments in building 1
    company.registerApartment(new Apartment("A-001", PropertyType.FOR_RENT, 60, 2, 1, PropertyStatus.AVAILABLE, 
    CityZone.URBAN, john, 1600, 101, 1), "BL-001");

    company.registerApartment(new Apartment("A-002", PropertyType.FOR_SALE, 90, 3, 2, PropertyStatus.AVAILABLE, 
    CityZone.URBAN, john, 350000, 201, 2), "BL-001");

    // Register apartments in building 2
    company.registerApartment(new Apartment("A-003", PropertyType.FOR_RENT,  75, 3, 1, PropertyStatus.AVAILABLE, 
    CityZone.SUBURBAN, jane, 1800, 101, 1), "BL-002");

    company.registerApartment(new Apartment("A-004", PropertyType.FOR_SALE,  100, 4, 2, PropertyStatus.AVAILABLE, 
    CityZone.SUBURBAN, jane, 450000, 201, 2), "BL-002");
}
    //Fr-01: Register Owner/Tenant
    private static void registerClient () {
        System.out.print("Owner or tenant? (O/T): ");
        String type = input.nextLine().trim().toUpperCase();
        System.out.print("First name: ");
        String firstName = input.nextLine();

        System.out.print("Last name: ");
        String lastName = input.nextLine();

        System.out.print("Primary Address: ");
        String primaryAddress = input.nextLine();

        System.out.print("Phone number: ");
        String phoneNumber = input.nextLine();

        System.out.print("Email Address: ");
        String emailAddress = input.nextLine();

        try {
            Person person;

            if(!type.equals("O") && !type.equals("T")) {
                System.out.println("Please enter O or T.");
                return;
            } else if (type.equals("O")){
                System.out.print("Bank Account Number: ");
                String bankAccountNo = input.nextLine();

                System.out.print("Tax ID: ");
                String taxId = input.nextLine();

                System.out.print("Preferred Payout Method (CHEQUE, WIRE_TRANSFER, E_TRANSFER, DIRECT_DEPOSIT): ");
                PayoutMethod preferredPayoutMethod = PayoutMethod.valueOf(input.nextLine().trim().toUpperCase());

                System.out.print("Commission Agreement Rate: ");
                double commissionAgreementRate = Double.parseDouble(input.nextLine());

                //Create the owner
                person = new PropertyOwner(firstName, lastName, primaryAddress, phoneNumber, emailAddress, bankAccountNo, taxId, preferredPayoutMethod, commissionAgreementRate);
            } else {
                System.out.print("Emergency Contact (name and 10-digit phone number): ");
                String emergencyContact = input.nextLine();

                System.out.print("Employment Status (EMPLOYED, UNEMPLOYED, STUDENT, RETIRED): ");
                EmploymentStatus employmentStatus = EmploymentStatus.valueOf(input.nextLine().trim().toUpperCase());

                System.out.print("Credit Rating Score: ");
                int creditRatingScore = Integer.parseInt(input.nextLine());

                //Create the tenant
                person = new Tenant(firstName, lastName, primaryAddress, phoneNumber, emailAddress, employmentStatus, creditRatingScore, emergencyContact);
            }

            if (company.registerPerson(person)) {
                System.out.println("Registered as " + person.getPersonId());
            } else {
                System.out.println("A person with this email is already registered. Please try a different email.");
            }
        } catch (IllegalArgumentException e){
            System.out.println("Invalid Input:" + e.getMessage());
        }
    }
    private static void listClient () {
        if (company.getPersons().isEmpty()) {
            System.out.println("No clients registered");
            return;
        }

        for (Person p : company.getPersons()) {
            System.out.println(p);
        }
    }

     // FR-02: Register a property

    private static void registerProperty() {
        try {

            System.out.print("House, Apartment, or Building (H/A/B):");
            String type = input.nextLine().trim().toUpperCase();

            // catching incorrect input
            if (!type.equals("H") && !type.equals("A") && !type.equals("B")) {
                throw new IllegalArgumentException("Invalid property selection");
            }

            // State Property ID
            System.out.print("Property ID: ");
            String propertyID = input.nextLine().trim();

            // check if property ID already registered
            if (company.findProperty(propertyID) != null) {
                throw new IllegalArgumentException("Property ID already exists");
            }

            // Specify rental or sale property
            System.out.print("Property Type (FOR_RENT, FOR_SALE): ");
            PropertyType propertyType = PropertyType.valueOf(input.nextLine().trim().toUpperCase());

            // Specify square meters
            System.out.print("Square meters: ");
            int area = Integer.parseInt(input.nextLine());

            // specify total rooms
            System.out.print("Total rooms: ");
            int rooms = Integer.parseInt(input.nextLine());

            // specify total bathrooms
            System.out.print("Total bathrooms: ");
            int bathrooms = Integer.parseInt(input.nextLine());

            // Specify city zone
            System.out.print("City Zone (URBAN, SUBURBAN, RURAL): ");
            CityZone zone = CityZone.valueOf(input.nextLine().trim().toUpperCase());

            // Specify Property Owner ID
            System.out.print("Property Owner ID: ");
            String ownerID = input.nextLine().trim();

            // Checking if Property Owner is registered
            Person person = company.findPerson(ownerID);

            if (!(person instanceof PropertyOwner)) {
                throw new IllegalArgumentException("Property owner must register before continuing");
            }

            PropertyOwner owner = (PropertyOwner) person;

            // specify price
            System.out.print("Price: ");
            double price = Double.parseDouble(input.nextLine());



            // Register a house
                if (type.equals("H")) {

                    // Specify physical address
                    System.out.print("Physical address: ");
                    String address = input.nextLine().trim();

                    // Checking if address is already registered
                    for (int i = 0; i < company.getProperties().size(); i++) {

                        // Checking if the address is registered to a house
                        if (company.getProperties().get(i) instanceof House) {

                            House house = (House) company.getProperties().get(i);

                            if (house.getPhysicalAddress().equalsIgnoreCase(address)) {
                                throw new IllegalArgumentException("House address already exists");
                            }
                        }
                            
                        // Checking if the address is registered to a building
                        if (company.getProperties().get(i) instanceof Building) {

                            Building building = (Building) company.getProperties().get(i);

                            if(building.getBuildingAddress().equalsIgnoreCase(address)) {
                                throw new IllegalArgumentException("Address already exists");
                            }
                        }
                    }

                    // Specify construction year
                    System.out.print("Construction year: ");
                    int year = Integer.parseInt(input.nextLine());

                    // Specify total floors
                    System.out.print("Total floors: ");
                    int floors = Integer.parseInt(input.nextLine());

                    // Create new House object
                    House house = new House(propertyID, propertyType, area, rooms, bathrooms, PropertyStatus.AVAILABLE, 
                    zone, owner, price, address, year, floors);

                    // add house to properties listing
                    company.registerHouse(house);

                    System.out.println("House successfully registered");

            // Register an apartment
                } else if (type.equals("A")) {

                    // specify buildling ID
                    System.out.print("Building ID: ");
                    String buildingID = input.nextLine().trim();

                    // checking if building is registered
                    Building buildingfound = null;

                    for (int i = 0; i < company.getProperties().size(); i++) {

                        if (company.getProperties().get(i) instanceof Building) {
                            Building building = (Building) company.getProperties().get(i);
                            
                            if (building.getBuildingID().equals(buildingID)) {
                                buildingfound = building;
                                break;
                            }
                        }
                    }

                    if (buildingfound == null) {
                        throw new IllegalArgumentException ("Building is not registered");
                    }


                    // specify unit number
                    System.out.print("Unit number: ");
                    int unit = Integer.parseInt(input.nextLine());

                    // checking if unit number already exists
                    for (int i = 0; i < buildingfound.getApartments().size(); i++) {

                        if (buildingfound.getApartments().get(i).getUnitNumber() == unit) {
                            throw new IllegalArgumentException("Unit number already exists in this building");
                        }
                    }

                    // specify floor number
                    System.out.print("Floor number: ");
                    int floor = Integer.parseInt(input.nextLine());
                    
                    // create new Apartment object
                    Apartment apartment = new Apartment(propertyID, propertyType, area, rooms, bathrooms, PropertyStatus.AVAILABLE,
                    zone, owner, price, unit, floor);
                    
                    // add apartment to properties listing
                    company.registerApartment(apartment, buildingID);

                    System.out.println("Apartment successfully registered");

            // Register a building
                } else if (type.equals("B")) {

                    // specify building name
                    System.out.print("Building name: ");
                    String buildingName = input.nextLine().trim();

                    // specify building address
                    System.out.print(("Building address: "));
                    String buildingAddress = input.nextLine().trim();

                    //specify building ID
                    System.out.print("Building ID: ");
                    String buildingID = input.nextLine().trim();

                    
                    for (int i = 0; i < company.getProperties().size(); i++) {
                        
                        // checking for duplicate building ID and building address
                        if (company.getProperties().get(i) instanceof Building) {

                            Building building = (Building) company.getProperties().get(i);

                            // checking if building ID already exists
                            if (building.getBuildingID().equals(buildingID)) {
                                throw new IllegalArgumentException("Building ID is already registered");
                            }

                            // checking if building address exists in buildings
                            if (building.getBuildingAddress().equalsIgnoreCase(buildingAddress)) {
                                throw new IllegalArgumentException("Building address is registered to another building");
                            }
                        }
                        // checking for duplicate addressess within houses
                        if (company.getProperties().get(i) instanceof House) {

                            House house = (House) company.getProperties().get(i);

                            if (house.getPhysicalAddress().equalsIgnoreCase(buildingAddress)) {
                                throw new IllegalArgumentException("Building Address is registered to another house");
                            }
                        } 
                    }
                    // create new Building object
                    Building building = new Building(propertyID, propertyType, area, rooms, bathrooms, PropertyStatus.AVAILABLE, 
                    zone, owner, price, buildingName, buildingAddress, buildingID, new ArrayList<Apartment>());

                    // add building to properties listings
                    company.registerBuilding(building);
                    System.out.println("Building registered");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid Input: " + e.getMessage());
            }
        }

    //FR-03: rent an available property
     private static void rentProperty () {
        try {
            System.out.print("Property ID: ");
            String propertyId = input.nextLine().trim();

            System.out.print("Tenant ID: ");
            String tenantId =input.nextLine().trim();

            System.out.print("Start date (YYYY-MM-DD): ");
            LocalDate startDate = LocalDate.parse(input.nextLine().trim());

            System.out.print("End date (YYYY-MM-DD): ");
            LocalDate endDate = LocalDate.parse(input.nextLine().trim());

            System.out.print("Monthly rent: ");
            double monthlyRent = Double.parseDouble(input.nextLine().trim());

            System.out.print("Security deposit: ");
            double deposit = Double.parseDouble(input.nextLine().trim());

            System.out.print("Payment frequency (WEEKLY, MONTHLY, QUARTERLY, ANNUALLY): ");
            PaymentFrequency frequency = PaymentFrequency.valueOf(input.nextLine().trim().toUpperCase());

            System.out.print("Company commission rate (example: 0.1 for 10%): ");
            double fee = Double.parseDouble(input.nextLine().trim());

            RentalAgreement rental = company.rentProperty(propertyId, tenantId, startDate, endDate, monthlyRent, deposit, frequency, fee);

            System.out.println("Rental agreement created: " + rental.getAgreementID());
            System.out.printf("Monthly rent: $%.2f%n", rental.getAgreedMonthlyRent()); //printf helps fomat numbers!
            System.out.printf("Commission: $%.2f%n", rental.getCommission());
            System.out.printf("Owner Net Amount: $%.2f%n", rental.getOwnerNetAmount());
        } catch (DateTimeParseException e) {
            System.out.println("Invalid Input: Dates must be in YYYY-MM-DD format");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Input: " + e.getMessage());
        }

    }

    private static void listProperties() {
        if(company.getProperties().isEmpty()) {
            System.out.println("No properties registered");
            return;
        }
        for (Property p : company.getProperties()) {

        String address = "";

        // check if p is a house
        if (p instanceof House) {

            House house = (House) p;
            address = house.getPhysicalAddress();

        // check if p is a building
        } else if (p instanceof Building) {

            Building building = (Building) p;
            address = building.getBuildingAddress();

        //check if p is an apartment
        } else if (p instanceof Apartment) {

            Apartment apartment = (Apartment) p;

            // Find the building containing the apartment
            for (Property b : company.getProperties()) {

                if (b instanceof Building) {

                    Building building = (Building) b;

                    if (building.getApartments().contains(apartment)) {

                        address = building.getBuildingAddress()
                         + ", Unit " + apartment.getUnitNumber();

                        break;
                    }
                }
            }
        }
        
    System.out.printf("%s | %s | %s | $%.2f | %s | %s%n",
        p.getPropertyId(),
        p.getPropertyType(),
        p.getZone(),
        p.getPrice(),
        p.getPropertyStatus(),
        address);
    }
}
    //FR-04: sell property

    public static void sellProperty() {

        try {

        // specify property ID    
        System.out.print("Property ID: ");
        String propertyID = input.nextLine().trim();

        // specify seller ID
        System.out.print("Seller ID: ");
        String sellerID = input.nextLine().trim();

        // specify buyer ID
        System.out.print("Buyer ID: ");
        String buyerID = input.nextLine().trim();

        // specify sale price
        System.out.print("Sale price: ");
        double salePrice = Double.parseDouble(input.nextLine().trim());

        // specify deed transfer number
        System.out.print("Deed transfer number: ");
        int deedTransferNumber = Integer.parseInt(input.nextLine().trim());

        // create sale agreement 
        SaleAgreement sale = company.sellProperty(propertyID, sellerID, buyerID, salePrice, deedTransferNumber);

        // Display sale information
        System.out.println("Property successfully sold");
        System.out.println("Agreement ID: " + sale.getAgreementID());

        System.out.printf("Sale price: $%.2f%n", sale.getAgreedSalePrice());
        System.out.printf("Commission: $%.2f%n", sale.getCommission());
        System.out.printf("Seller's net amount: $%.2f%n", sale.getOwnerNetAmount());

        // Retrieve and display the new property owner
        Property property = company.findProperty(propertyID);

        System.out.println("New owner ID: " + property.getPropertyOwner().getPersonId());

    } catch (IllegalArgumentException e) {
        System.out.println("Invalid input: " + e.getMessage());
    }

    }


    
    //FR-05: search engine
    private static void searchProperties() {
        try {
            System.out.print("Please enter a Zone (URBAN, SUBURBAN, RURAL):");
            String zoneText = input.nextLine().trim();
            CityZone zone = null;
            if (!zoneText.isEmpty()) {
                zone = CityZone.valueOf(zoneText.toUpperCase());
            }

            //min price
            System.out.print("Minimum price or Enter for none: ");
            String minText = input.nextLine().trim();
            double minPrice = 0;
            if(!minText.isEmpty()) {
                minPrice = Double.parseDouble(minText);
            }

            //max price
            System.out.print("Maximum price or Enter for none: ");
            String maxText = input.nextLine().trim();
            double maxPrice = Double.MAX_VALUE;
            if(!maxText.isEmpty()) {
                maxPrice = Double.parseDouble(maxText);
            }

            //status
            System.out.print("Please enter Status (AVAILABLE, RENTED, SOLD): ");
            String statusText = input.nextLine().trim();
            PropertyStatus status = null;
            if (!statusText.isEmpty()) {
                status = PropertyStatus.valueOf(statusText.toUpperCase());
            }

            //type
            System.out.print("Please enter Type (FOR_RENT, FOR_SALE): ");
            String typeText = input.nextLine().trim();
            PropertyType type = null;
            if (!typeText.isEmpty()) {
                type = PropertyType.valueOf(typeText.toUpperCase());
            }
            
            //sort
            System.out.print("Sort by (PRICE, ZONE, AVAILABILITY) or Enter for none: ");
            String sortText = input.nextLine().trim();
            SortOption sortBy = null;
            if (!sortText.isEmpty()) {
                sortBy = SortOption.valueOf(sortText.toUpperCase());
            }

            //search
            SearchFilter filter = new SearchFilter(zone, minPrice, maxPrice, status, type, sortBy);
            List<Property> results = company.searchProperty(filter);

            if (results.isEmpty()) {
                System.out.println("No properties match");
            } else {
                for (Property p : results) {
                    System.out.printf("%s | %s | %s | $%.2f | %s%n",
                        p.getPropertyId(),
                        p.getPropertyType(),
                        p.getZone(),
                        p.getPrice(),
                        p.getPropertyStatus());
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // FR-06: Report transaction period
private static void reportTransactions() {

    try {
        
        // specify start date
        System.out.print("Start date (YYYY-MM-DD): ");
        LocalDate startDate = LocalDate.parse(input.nextLine().trim());

        // specify end date
        System.out.print("End date (YYYY-MM-DD): ");
        LocalDate endDate = LocalDate.parse(input.nextLine().trim());

        //specify if including rentals or not
        System.out.print("Include rentals? (Y/N): ");
        String rentals = input.nextLine().trim().toUpperCase();

        // specify if including sales or not
        System.out.print("Include sales? (Y/N): ");
        String sales = input.nextLine().trim().toUpperCase();

        // Check if selections are valid
        if ((!rentals.equals("Y") && !rentals.equals("N")) ||
            (!sales.equals("Y") && !sales.equals("N"))) {
            throw new IllegalArgumentException("Invalid selection");
        }

        boolean includeRentals = rentals.equals("Y");
        boolean includeSales = sales.equals("Y");

        // Retrieve transactions
        ArrayList<Agreement> transactions = company.reportTransactions(
            startDate, endDate, includeRentals, includeSales
        );

        // Check if there are no transactions
        if (transactions.size() == 0) {
            System.out.println("No transactions found in date range");
            return;
        }

        // Display transactions
        for (int i = 0; i < transactions.size(); i++) {

            Agreement agreement = transactions.get(i);

            // print out agreement ID and creation date
            System.out.println("--------------------");
            System.out.println("Agreement ID: " + agreement.getAgreementID());
            System.out.println("Date: " + agreement.getCreationDate());

            //check if its a rental agreement
            if (agreement instanceof RentalAgreement) {

                RentalAgreement rental = (RentalAgreement) agreement;

                // prints out monthly rent, commission, and owner net amount
                System.out.println("Transaction type: Rental");
                System.out.printf("Monthly rent: $%.2f%n", rental.getAgreedMonthlyRent());
                System.out.printf("Commission: $%.2f%n", rental.getCommission());
                System.out.printf("Owner net amount: $%.2f%n", rental.getOwnerNetAmount());

            //check if its a sale agreement
            } else if (agreement instanceof SaleAgreement) {

                SaleAgreement sale = (SaleAgreement) agreement;

                // prints out sale price, commission, and owner net amount
                System.out.println("Transaction type: Sale");
                System.out.printf("Sale price: $%.2f%n", sale.getAgreedSalePrice());
                System.out.printf("Commission: $%.2f%n", sale.getCommission());
                System.out.printf("Seller net amount: $%.2f%n", sale.getOwnerNetAmount());
            }
        }

        System.out.println("--------------------");
        System.out.println("Total transactions: " + transactions.size());

    } catch (DateTimeParseException e) {
        System.out.println("Error: Dates must be in YYYY-MM-DD format");

    } catch (IllegalArgumentException e) {
        System.out.println("Error: " + e.getMessage());
    }
}
    

    //FR-07: estimate rent and management amounts for property
    private static void rentEstimation(){
        try {
            System.out.print("Property ID: ");
            String propertyId = input.nextLine().trim();
            RentEstimate estimate = company.estimateRent(propertyId);

            System.out.println("Rent estimation for " + propertyId + ":");
            System.out.printf("Suggested rent: $%.2f%n", estimate.getSuggestedRent());
            System.out.printf("Range $%.2f to $%.2f%n", estimate.getLowRent(), estimate.getHighRent());
            System.out.printf("Management fee: $%.2f%n", estimate.getManagementFee());
            System.out.printf("Maintenance cost: $%.2f%n", estimate.getMaintenanceCost());
            System.out.printf("Owner net income: $%.2f%n", estimate.getOwnerNetIncome());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    //FR-08: modify clients details
    private static void updateClient () {
        System.out.print("Client ID: ");
        String id = input.nextLine().trim();

        //find the person
        Person person = company.findPerson(id);
        if(person == null) {
            System.out.println("Client is not found");
            return;
        }
        System.out.println("Client details: " + person);
        System.out.println("Update Information:");
        System.out.println("1. Phone number");
        System.out.println("2. Email address");
        System.out.println("3. Primary address");
        System.out.print("Choose: ");
        String text = input.nextLine().trim();

        System.out.print("New value: ");
        String newText = input.nextLine().trim();

        try {
            boolean updated;
            if (text.equals("1")) {
                updated = company.updatePerson(id, newText, null, null);
            } else if (text.equals("2")) {
                updated = company.updatePerson(id, null, newText, null);
            } else if (text.equals("3")) {
                updated = company.updatePerson(id, null, null, newText);
            } else {
                System.out.println("Invalid option. Please try again");
                return;
            }
            if (updated) {
                System.out.println("Client updated: " + company.findPerson(id));
            } else {
                System.out.println("Email address has already been registered");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " +e.getMessage());
        }
    }   

    //FR-08: delete a client
    private static void deleteClient () {
        System.out.print("Client ID: ");
        String id = input.nextLine().trim();

        Person person = company.findPerson(id);
        if (person == null) {
            System.out.println("Client does not exist");
            return;
        }
        System.out.println("Deleting: " + person);

        if (company.deletePerson(id)) {
            System.out.println("Client deleted");
        } else {
            System.out.println("Cannot delete client. Client still owns a property or has an active rental agreement");
        }
    }

    // FR-09: Modify a property
// FR-09: Modify a property
private static void modifyProperty() {

    try {

        System.out.print("Property ID: ");
        String propertyID = input.nextLine().trim();

        System.out.println("1. Modify area");
        System.out.println("2. Modify total rooms");
        System.out.println("3. Modify total bathrooms");
        System.out.println("4. Modify city zone");
        System.out.println("5. Modify price");

        System.out.print("Choose: ");
        String choice = input.nextLine().trim();

        System.out.print("New value: ");
        String value = input.nextLine().trim();

        switch (choice) {

            case "1":
                company.modifyProperty(propertyID,
                    Integer.parseInt(value), null, null, null, null);
                break;

            case "2":
                company.modifyProperty(propertyID,
                    null, Integer.parseInt(value), null, null, null);
                break;

            case "3":
                company.modifyProperty(propertyID,
                    null, null, Integer.parseInt(value), null, null);
                break;

            case "4":
                company.modifyProperty(propertyID,
                    null, null, null, CityZone.valueOf(value.toUpperCase()), null);
                break;

            case "5":
                company.modifyProperty(propertyID,
                    null, null, null, null, Double.parseDouble(value));
                break;

            default:
                throw new IllegalArgumentException("Invalid selection");
        }

        System.out.println("Property successfully modified");

    } catch (IllegalArgumentException e) {
        System.out.println("Invalid input: " + e.getMessage());
    }
}

// FR-09: Delete a property
private static void deleteProperty() {

    try {

        System.out.print("Property ID: ");
        String propertyID = input.nextLine().trim();

        company.deleteProperty(propertyID);

        System.out.println("Property successfully deleted");

    } catch (IllegalArgumentException e) {
        System.out.println("Invalid Input: " + e.getMessage());
    }
}

        
}
