
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class DonorAvailability {

    public static void updateAvailability(Scanner input) {

        System.out.println("===== DONOR AVAILABILITY =====");
        System.out.println("Type B at any step to go back.");

        System.out.print("Enter Donor Phone Number: ");
        String phone = input.nextLine().trim();

        if (phone.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return;
        }

        System.out.println("1. Available");
        System.out.println("2. Not Available");

        System.out.print("Enter your choice: ");
        String choice = input.nextLine();

        if (choice.equalsIgnoreCase("B")) {
            System.out.println("Returning to Main Menu...");
            return;
        }

        String status;

        if (choice.equals("1")) {
            status = "Available";
        }
        else if (choice.equals("2")) {
            status = "Not Available";
        }
        else {
            System.out.println("Invalid Choice!");
            return;
        }

        saveAvailability(phone, status);
    }

    public static void saveAvailability(String phone, String status) {

        ArrayList<String> records = new ArrayList<>();
        boolean found = false;

        try (BufferedReader reader =
                new BufferedReader(new FileReader("donor_details.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if ((data.length == 4 || data.length == 5)
                        && data[2].trim().equals(phone)) {

                    if (data.length == 4) {
                        line = line + "|" + status;
                    }
                    else {
                        data[4] = status;
                        line = String.join("|", data);
                    }

                    found = true;
                }

                records.add(line);
            }

        } catch (IOException e) {
            System.out.println("Donor Data File Error!");
            return;
        }

        if (!found) {
            System.out.println("Donor Not Found!");
            return;
        }

        try (FileWriter writer =
                new FileWriter("donor_details.txt")) {

            for (String record : records) {
                writer.write(record + "\n");
            }

            System.out.println("Availability Updated Successfully!");
            System.out.println("Your Status: " + status);

        } catch (IOException e) {
            System.out.println("File Error!");
        }
    }
}
