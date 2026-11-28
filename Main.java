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
            System.out.println("0. Exit");
            System.out.println("Choose: ");
            
            String choice = input.nextLine();

            switch (choice) {
                case "1": registerClient(); break; 
                case "2": listClient(); break; 
                case "3": updateClient(); break; 
                case "4": deleteClient(); break; 
                case "0": running = false; break; 
                default: System.out.println("Invalid option. Please choose a number from the menu.");
            }
        }
    }

    private static void loadData () {}
    private static void registerClient () {}
    private static void listClient () {}
    private static void updateClient () {}
    private static void deleteClient () {}

}
