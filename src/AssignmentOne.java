import java.util.ArrayList;

public class AssignmentOne {
    private static final ArrayList<Appointment> appointments = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("// Part 3 – Using classes and objects");

        GeneralPractitioner gp1 = new GeneralPractitioner(101, "Dr. Zhang", "Family Medicine", 25);
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "Dr. Li", "Primary Care", 30);
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "Dr. Wang", "General Practice", 20);

        Surgeon surgeon1 = new Surgeon(201, "Dr. Chen", "Surgery", "Cardiac Surgery", true);
        Surgeon surgeon2 = new Surgeon(202, "Dr. Zhao", "Surgery", "Orthopedic Surgery", false);

        System.out.println("=== Displaying All Health Professionals ===");
        gp1.printHealthProfessionalDetails();
        gp2.printHealthProfessionalDetails();
        gp3.printHealthProfessionalDetails();
        surgeon1.printHealthProfessionalDetails();
        surgeon2.printHealthProfessionalDetails();

        System.out.println("---");

        System.out.println("// Part 5 – Collection of appointments");

        demonstrateAppointmentSystem(gp1, gp2, surgeon1, surgeon2);

        System.out.println("---");
    }

    public static void createAppointment(String patientName, String patientMobile,
                                         String timeSlot, HealthProfessional doctor) {
        if (patientName.isEmpty() || patientMobile.isEmpty() || timeSlot.isEmpty() || doctor == null) {
            System.out.println("Error: All appointment details are required!");
            return;
        }

        Appointment newAppointment = new Appointment(patientName, patientMobile, timeSlot, doctor);
        appointments.add(newAppointment);
        System.out.println("Appointment created for: " + patientName);
    }

    public static void printExistingAppointments() {
        System.out.println("\n=== Current Appointments ===");
        if (appointments.isEmpty()) {
            System.out.println("No appointments scheduled.");
        } else {
            for (int i = 0; i < appointments.size(); i++) {
                System.out.println("Appointment #" + (i + 1) + ":");
                appointments.get(i).printAppointmentDetails();
            }
        }
        System.out.println("Total appointments: " + appointments.size());
    }

    public static void cancelBooking(String mobilePhone) {
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getPatientMobile().equals(mobilePhone)) {
                System.out.println("Cancelling appointment with mobile: " + mobilePhone);
                appointments.remove(i);
                System.out.println("Appointment cancelled successfully.");
                return;
            }
        }
        System.out.println("No appointment found with mobile: " + mobilePhone);
    }

    public static void demonstrateAppointmentSystem(GeneralPractitioner gp1, GeneralPractitioner gp2,
                                                    Surgeon surgeon1, Surgeon surgeon2) {

        System.out.println("Creating appointments...");

        createAppointment("Patient A", "0411111111", "09:00", gp1);
        createAppointment("Patient B", "0422222222", "10:30", gp2);
        createAppointment("Patient C", "0433333333", "14:00", surgeon1);
        createAppointment("Patient D", "0444444444", "15:30", surgeon2);

        printExistingAppointments();

        System.out.println("\nCancelling one appointment...");
        cancelBooking("0422222222");

        System.out.println("\nUpdated appointments:");
        printExistingAppointments();
    }
}