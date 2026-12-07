
import java.util.Scanner;

public class Registration {

    public static void register(Scanner input) {

        System.out.println("===== REGISTRATION =====");
        System.out.println("Type B at any step to go back to Main Menu.");

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        if (name.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return;
        }

        System.out.print("Enter your email: ");
        String email = input.nextLine();

        if (email.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return;
        }

        System.out.print("Enter your phone number: ");
        String phone = input.nextLine();

        if (phone.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return;
        }

        System.out.print("Enter your password: ");
        String password = input.nextLine();

        if (password.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return;
        }

        System.out.print("Confirm your password: ");
        String confirm = input.nextLine();

        if (confirm.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return;
        }

        if (!email.contains("@") || !email.contains(".")) {
            System.out.println("Invalid Email!");
        }
        else if (phone.length() != 11 || !phone.startsWith("01")) {
            System.out.println("Invalid Phone Number!");
        }
        else if (!PasswordValidator.isValid(password)) {
            System.out.println("Password must contain lowercase, uppercase, number and symbol!");
        }
        else if (!password.equals(confirm)) {
            System.out.println("Password does not match!");
        }
        else {
            DonorFile.saveDonor(name, email, phone, password);

            System.out.println("Registration Successful!");
            System.out.println("Welcome, " + name);
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        register(input);
    }
}
