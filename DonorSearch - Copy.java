
import java.util.Scanner;

public class DonorSearch {

    public static void searchDonor(Scanner input) {

        System.out.println("===== DONOR SEARCH =====");
        System.out.println("B. Back to Main Menu");

        System.out.print("Enter Blood Group to Search: ");
        String bloodGroup = input.nextLine();

        if (bloodGroup.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return;
        }

        DonorFile.searchDonor(bloodGroup);
    }
}
