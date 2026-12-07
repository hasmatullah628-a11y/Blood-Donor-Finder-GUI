
import java.util.Scanner;

public class DonorRegistration {

    public static void registerDonor(Scanner input) {

        System.out.println("===== DONOR REGISTRATION =====");
        System.out.println("Type B at any step to go back to Main Menu.");

        System.out.print("Enter Donor Name: ");
        String name = input.nextLine();

        if (name.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return;
        }

        System.out.print("Enter Blood Group: ");
        String bloodGroup = input.nextLine();

        if (bloodGroup.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return;
        }

        System.out.print("Enter Phone Number: ");
        String phone = input.nextLine();

        if (phone.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return;
        }

        System.out.print("Enter Location: ");
        String location = input.nextLine();

        if (location.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return;
        }

        System.out.println("\n===== DONOR AVAILABILITY =====");
        System.out.println("1. Available");
        System.out.println("2. Not Available");

        System.out.print("Enter Choice: ");
        String choice = input.nextLine();

        if (choice.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return;
        }

        String availability;

        if (choice.equals("1")) {
            availability = "Available";
        } 
        else if (choice.equals("2")) {
            availability = "Not Available";
        } 
        else {
            System.out.println("Invalid Choice!");
            return;
        }

        Donor donor = new Donor(
            name, bloodGroup, phone, location, availability
        );

        donor.displayDonor();

        DonorFile.saveDonorDetails(
            name, bloodGroup, phone, location, availability
        );
    }
}
