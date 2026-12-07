
public class Donor {

    private String name;
    private String bloodGroup;
    private String phone;
    private String location;
    private String availability;

    // Constructor with 4 parameters
    public Donor(String name, String bloodGroup,
                 String phone, String location) {

        this(name, bloodGroup, phone, location, "Available");
    }

    // Constructor with 5 parameters
    public Donor(String name, String bloodGroup,
                 String phone, String location,
                 String availability) {

        this.name = name;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
        this.location = location;
        this.availability = availability;
    }

    public void displayDonor() {

        System.out.println("===== DONOR INFORMATION =====");
        System.out.println("Name: " + name);
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("Phone: " + phone);
        System.out.println("Location: " + location);
        System.out.println("Availability: " + availability);
    }
}
