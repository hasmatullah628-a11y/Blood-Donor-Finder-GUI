
import java.util.Scanner;

public class BloodRequest {

    public static void requestBlood(Scanner input) {

        System.out.println("===== BLOOD REQUEST =====");
        System.out.println("Type B at any step to go back to Main Menu.");

        System.out.print("Enter Patient Name: ");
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

        System.out.print("Enter Hospital/Location: ");
        String location = input.nextLine();

        if (location.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return;
        }

        DonorFile.saveBloodRequest(
            name, bloodGroup, phone, location
        );

        System.out.println("Blood Request Submitted!");
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        requestBlood(input);
    }
}
