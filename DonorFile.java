
import java.io.*;
import java.security.MessageDigest;
import java.util.ArrayList;

public class DonorFile {

    // Hash Password
    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] result = md.digest(password.getBytes());

            StringBuilder hex = new StringBuilder();

            for (byte b : result) {
                hex.append(String.format("%02x", b));
            }

            return hex.toString();

        } catch (Exception e) {
            return "";
        }
    }

    // Save User Registration
    public static void saveDonor(String name, String email,
                                 String phone, String password) {
        try (FileWriter file = new FileWriter("donors.txt", true)) {

            String hashedPassword = hashPassword(password);

            file.write(name + "|" + email + "|" + phone
                    + "|" + hashedPassword + "\n");

            System.out.println("User Information Saved!");

        } catch (IOException e) {
            System.out.println("File Error!");
        }
    }

    // Check Login
    public static boolean checkLogin(String email, String password) {
        try (BufferedReader reader =
                new BufferedReader(new FileReader("donors.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|", -1);

                if (data.length == 4 &&
                    data[1].equals(email) &&
                    data[3].equals(hashPassword(password))) {
                    return true;
                }
            }

        } catch (IOException e) {
            System.out.println("File Error!");
        }

        return false;
    }

    // Update Password
    public static boolean updatePassword(String email, String newPassword) {

        ArrayList<String> records = new ArrayList<>();
        boolean found = false;

        try (BufferedReader reader =
                new BufferedReader(new FileReader("donors.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|", -1);

                if (data.length == 4 && data[1].equals(email)) {
                    data[3] = hashPassword(newPassword);
                    line = String.join("|", data);
                    found = true;
                }

                records.add(line);
            }

            if (!found) {
                return false;
            }

            try (FileWriter writer = new FileWriter("donors.txt")) {
                for (String record : records) {
                    writer.write(record + "\n");
                }
            }

            return true;

        } catch (IOException e) {
            System.out.println("File Error!");
            return false;
        }
    }

    // Save Donor Details - Old Method
    public static void saveDonorDetails(String name, String bloodGroup,
                                        String phone, String location) {

        saveDonorDetails(name, bloodGroup, phone, location, "Not Set");
    }

    // Save Donor Details with Availability
    public static void saveDonorDetails(String name, String bloodGroup,
                                        String phone, String location,
                                        String availability) {

        try (FileWriter file =
                new FileWriter("donor_details.txt", true)) {

            file.write(name + "|" + bloodGroup + "|"
                    + phone + "|" + location + "|"
                    + availability + "\n");

            System.out.println("Donor Information Saved Successfully!");

        } catch (IOException e) {
            System.out.println("File Error!");
        }
    }

    // Display All Donors
    public static void showDonors() {

        try (BufferedReader reader =
                new BufferedReader(new FileReader("donor_details.txt"))) {

            String line;
            boolean found = false;

            System.out.println("===== ALL DONORS =====");

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|", -1);

                if (data.length == 4 || data.length == 5) {

                    String availability = (data.length == 5)
                            ? data[4] : "Not Set";

                    System.out.println("Name: " + data[0]);
                    System.out.println("Blood Group: " + data[1]);
                    System.out.println("Phone: " + data[2]);
                    System.out.println("Location: " + data[3]);
                    System.out.println("Availability: " + availability);
                    System.out.println("----------------------");

                    found = true;
                }
            }

            if (!found) {
                System.out.println("No Donor Found!");
            }

        } catch (IOException e) {
            System.out.println("No Donor Data Available!");
        }
    }

    // Search Donor by Blood Group
    public static void searchDonor(String bloodGroup) {

        try (BufferedReader reader =
                new BufferedReader(new FileReader("donor_details.txt"))) {

            String line;
            boolean found = false;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|", -1);

                if ((data.length == 4 || data.length == 5) &&
                    data[1].equalsIgnoreCase(bloodGroup)) {

                    String availability = (data.length == 5)
                            ? data[4] : "Not Set";

                    System.out.println("Donor Found!");
                    System.out.println("Name: " + data[0]);
                    System.out.println("Blood Group: " + data[1]);
                    System.out.println("Phone: " + data[2]);
                    System.out.println("Location: " + data[3]);
                    System.out.println("Availability: " + availability);

                    found = true;
                }
            }

            if (!found) {
                System.out.println("No Donor Found!");
            }

        } catch (IOException e) {
            System.out.println("No Donor Data Available!");
        }
    }

    // Save Blood Request
    public static void saveBloodRequest(String name, String bloodGroup,
                                        String phone, String location) {

        try (FileWriter file =
                new FileWriter("blood_requests.txt", true)) {

            file.write(name + "|" + bloodGroup + "|"
                    + phone + "|" + location + "\n");

            System.out.println("Blood Request Saved Successfully!");

        } catch (IOException e) {
            System.out.println("File Error!");
        }
    }
}
