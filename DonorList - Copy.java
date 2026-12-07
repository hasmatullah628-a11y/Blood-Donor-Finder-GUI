
import java.util.Scanner;

public class DonorList {

    public static void showDonorList(Scanner input) {

        System.out.println("===== VIEW DONOR LIST =====");

        DonorFile.showDonors();

        System.out.println("\nType B to go back to Main Menu.");

        String choice = input.nextLine();

        if (choice.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return;
        }

        System.out.println("Invalid Choice! Returning to Main Menu...");
    }
}
