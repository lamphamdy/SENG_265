import Model.*;

public class Test {
    public static void main(String[] args) {
        RealEstateCompany company = new RealEstateCompany("Test Real Estate", null, null, null, null);

        //Test Registering people
        PropertyOwner john = new PropertyOwner("John", "Doe", "XX-JANE Street",  "1112223334", "johndoe@gmail.com", "123456789", "TX-12", PayoutMethod.E_TRANSFER, 0.12);

        System.out.println("Registering John Doe: " + company.registerPerson(john)); // Expected: true
        System.out.println("Registering John Doe again: " + company.registerPerson(john)); // Expected: false

        PropertyOwner jane = new PropertyOwner("Jane", "Smith", "YY-MAIN Street",  "2223334455", "janesmith@gmail.com", "987654321", "TX-13", PayoutMethod.E_TRANSFER, 0.12);

        System.out.println("Registering Jane Smith: " + company.registerPerson(jane)); // Expected: true
        System.out.println("Registering Jane Smith again: " + company.registerPerson(jane)); // Expected: false
    }
}
