// 680610778 Peerawish Makheaw
public class Patient {
    private static final int THIS_YEAR = 2026;          // current year used to validate birth year
    private static final String[] VALID_BLOOD_GROUPS = {"A", "B", "AB", "O"};

    private int id;              // patient's ID
    private String name;         // patient's full name
    private int birthYear;       // patient's year of birth (CE)
    private double height;       // patient's height in centimeters
    private double weight;       // patient's weight in kilograms
    private String bloodGroup;   // patient's blood group (A, B, AB, O)
    private String phoneNumber;  // patient's phone number, e.g. 123-456-7890

    /**
     * Full constructor: every other constructor chains to this one.
     * Invalid values are replaced with safe defaults.
     */
    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        this.id = id;
        this.name = name;

        if (birthYear <= THIS_YEAR)
            this.birthYear = birthYear;
        else
            this.birthYear = 2000;

        if (30 <= height && height <= 300)
            this.height = height;
        else
            this.height = 5;

        if (0.5 <= weight && weight <= 500)
            this.weight = weight;
        else
            this.weight = 0.5;

        if (isValidBloodGroup(bloodGroup))
            this.bloodGroup = bloodGroup.toUpperCase();
        else
            this.bloodGroup = "Unknown";

        if (isValidPhoneNumber(phoneNumber))
            this.phoneNumber = phoneNumber;
        else
            this.phoneNumber = "Unknown";
    }

    /** Constructor from Lab 02 (no blood group / phone number). */
    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    /** Default constructor. */
    public Patient() {
        this(999, "Unknown", THIS_YEAR, 160, 60);
    }

    // ---------- validation helpers ----------

    /** A blood group is valid if it is A, B, AB or O (case-insensitive). */
    private static boolean isValidBloodGroup(String bloodGroup) {
        if (bloodGroup == null)
            return false;
        for (String group : VALID_BLOOD_GROUPS) {
            if (group.equalsIgnoreCase(bloodGroup.trim()))
                return true;
        }
        return false;
    }

    /** A phone number is valid if it has the format ddd-ddd-dddd. */
    private static boolean isValidPhoneNumber(String phoneNumber) {
        return phoneNumber != null && phoneNumber.matches("\\d{3}-\\d{3}-\\d{4}");
    }

    // ---------- getters ----------

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getAge(int currentYear) {
        if (currentYear > 2000)
            return currentYear - this.birthYear;
        return -1;
    }

    /**
     * BMI = weight (kg) / (height (m))^2
     * Height is stored in centimeters, so it is converted to meters first.
     */
    public double getBMI() {
        double heightInMeters = height / 100.0;
        return weight / (heightInMeters * heightInMeters);
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Patient Blood Group: " + bloodGroup + "\n" +
                "Patient Phone Number: " + phoneNumber;
    }
}
