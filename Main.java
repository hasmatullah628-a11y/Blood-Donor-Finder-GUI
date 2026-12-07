
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== BLOOD DONOR FINDER SYSTEM =====");
            System.out.println("1. Login");
            System.out.println("2. Registration");
            System.out.println("3. Forgot Password");
            System.out.println("4. Donor Registration");
            System.out.println("5. View Donor List");
            System.out.println("6. Search Donor");
            System.out.println("7. Blood Request");
            System.out.println("8. Logout");
            System.out.println("9. Exit");
            System.out.println("10. Update Donor Availability");

            System.out.print("Enter your choice: ");
            String choice = input.nextLine();

            if (choice.equals("1")) {
                Login.login(input);
            }
            else if (choice.equals("2")) {
                Registration.register(input);
            }
            else if (choice.equals("3")) {
                ForgotPassword.resetPassword(input);
            }
            else if (choice.equals("4")) {
                DonorRegistration.registerDonor(input);
            }
            else if (choice.equals("5")) {
                DonorList.showDonorList(input);
            }
            else if (choice.equals("6")) {
                DonorSearch.searchDonor(input);
            }
            else if (choice.equals("7")) {
                BloodRequest.requestBlood(input);
            }
            else if (choice.equals("8")) {
                Logout.logout();
            }
            else if (choice.equals("9")) {
                System.out.println("Thank you for using Blood Donor Finder System!");
                break;
            }
            else if (choice.equals("10")) {
                DonorAvailability.updateAvailability(input);
            }
            else {
                System.out.println("Invalid Choice!");
            }
        }

        input.close();
    }
}
