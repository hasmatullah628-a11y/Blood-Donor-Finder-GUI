
import java.util.Scanner;

public class Login {

    public static boolean login(Scanner input) {

        System.out.println("===== LOGIN =====");
        System.out.println("Type B at any step to go back to Main Menu.");

        System.out.print("Enter your email: ");
        String email = input.nextLine();

        if (email.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return false;
        }

        System.out.print("Enter your password: ");
        String password = input.nextLine();

        if (password.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return false;
        }

        if (DonorFile.checkLogin(email, password)) {

            System.out.println("Login Successful!");
            System.out.println("Welcome!");

            return true;
        }
        else {

            System.out.println("Invalid Email or Password!");

            return false;
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        login(input);
    }
}
