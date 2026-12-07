
import java.util.Scanner;

public class PasswordValidator {

    public static boolean isValid(String password) {

        boolean lower = false;
        boolean upper = false;
        boolean number = false;
        boolean symbol = false;

        for (int i = 0; i < password.length(); i++) {

            char ch = password.charAt(i);

            if (ch >= 'a' && ch <= 'z')
                lower = true;
            else if (ch >= 'A' && ch <= 'Z')
                upper = true;
            else if (ch >= '0' && ch <= '9')
                number = true;
            else
                symbol = true;
        }

        return lower && upper && number && symbol;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Password: ");
        String password = input.nextLine();

        if (isValid(password)) {
            System.out.println("Password is Valid!");
        } else {
            System.out.println("Password is Invalid!");
        }

        input.close();
    }
}
