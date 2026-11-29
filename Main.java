import Model.*;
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
            System.out.println("0. Exit");
            System.out.println("Choose: ");
            
            String choice = input.nextLine();

            switch (choice) {
                case "1": registerClient(); break; 
                case "2": listClient(); break; 
                case "3": updateClient(); break; 
                case "4": deleteClient(); break; 
                case "5": rentProperty(); break;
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
                System.out.print("Emergency Contact: ");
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
        for (Person p : company.getPersons()) {
            System.out.println(p);
        }
    }
    private static void updateClient () {
}
    private static void deleteClient () {}

     private static void rentProperty () {}

}
