
import java.util.Scanner;

public class ForgotPassword {

    public static void resetPassword(Scanner input) {

        System.out.println("===== FORGOT PASSWORD =====");
        System.out.println("Type B at any step to go back to Main Menu.");

        System.out.print("Enter your registered email: ");
        String email = input.nextLine();

        if (email.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return;
        }

        System.out.print("Enter new password: ");
        String newPassword = input.nextLine();

        if (newPassword.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return;
        }

        if (!PasswordValidator.isValid(newPassword)) {
            System.out.println("Password must contain lowercase, uppercase, number and symbol!");
            return;
        }

        System.out.print("Confirm new password: ");
        String confirm = input.nextLine();

        if (confirm.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return;
        }

        if (!newPassword.equals(confirm)) {
            System.out.println("Password does not match!");
            return;
        }

        if (DonorFile.updatePassword(email, newPassword)) {
            System.out.println("Password Updated Successfully!");
        } else {
            System.out.println("Email Not Found!");
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        resetPassword(input);
    }
}
