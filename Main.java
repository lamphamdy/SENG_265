import Model.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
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
                case "0": running = false; break; 
                default: System.out.println("Invalid option. Please choose a number from the menu.");
            }
        }
    }

    private static void loadData () {
        company.registerPerson(new PropertyOwner("John", "Doe", "XX-JANE Street",
                                                  "1112223334", "johndoe@gmail.com", "123456789",
                                                 "TX-12", PayoutMethod.E_TRANSFER, 0.12));
        company.registerPerson(new PropertyOwner("Jane", "Smith", "YY-MAIN Street",  "2223334455",
                                                     "janesmith@gmail.com", "987654321", "TX-13",
                                                     PayoutMethod.E_TRANSFER, 0.12));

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
            System.out.println("Error: " + e.getMessage());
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

            System.out.print("Payment frequency (MONTHLY, QUARTERLY, ANNUALLY): ");
            PaymentFrequency frequency = PaymentFrequency.valueOf(input.nextLine().trim().toUpperCase());

            System.out.print("Company commission rate (example: 0.1 for 10%): ");
            double fee = Double.parseDouble(input.nextLine().trim());

            RentalAgreement rental = company.rentProperty(propertyId, tenantId, startDate, endDate, monthlyRent, deposit, frequency, fee);

            System.out.println("Rental agreement created: " + rental.getAgreementID());
            System.out.printf("Monthly rent: $%.2f%n", rental.getAgreedMonthlyRent()); //printf helps fomat numbers!
            System.out.printf("Commission: $%.2f%n", rental.getCommission());
            System.out.printf("Owner Net Amount: $%.2f%n", rental.getOwnerNetAmount());
        } catch (DateTimeParseException e) {
            System.out.println("Error: Dates must be in YYYY-MM-DD format");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

    private static void listProperties() {
        if(company.getProperties().isEmpty()) {
            System.out.println("No properties registered");
            return;
        }
        for (Property p : company.getProperties()) {
            System.out.printf("%s | %s | %s | $%.2f | %s%n",
                p.getPropertyId(),
                p.getPropertyType(),
                p.getZone(),
                p.getPrice(),
                p.getPropertyStatus());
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
}
