// 680610778 Peerawish Makheaw
public class Lab03 {
    public static void main(String[] args) {
        int currentYear = 2026;

        // Example usage from the assignment
        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.println(patient.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n", patient.getBMI());
        System.out.println();

        // Invalid blood group and phone number -> replaced with "Unknown"
        Patient invalidPatient = new Patient(1002, "Joe Dohn", 1990, 160.0, 65.0, "Z", "0812345678");
        System.out.println("Blood Group: " + invalidPatient.getBloodGroup());
        System.out.println("Phone Number: " + invalidPatient.getPhoneNumber());
        System.out.printf("Patient BMI: %.2f%n", invalidPatient.getBMI());
        System.out.println();

        // Default constructor (chained)
        Patient defaultPatient = new Patient();
        System.out.println(defaultPatient.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n", defaultPatient.getBMI());
    }
}
