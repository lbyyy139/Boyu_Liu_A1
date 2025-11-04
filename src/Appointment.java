public class Appointment {
    private final String patientName;
    private final String patientMobile;
    private final String timeSlot;
    private final HealthProfessional selectedDoctor;

    public Appointment() {
        this.patientName = "Unknown";
        this.patientMobile = "0000000000";
        this.timeSlot = "00:00";
        this.selectedDoctor = null;
    }

    public Appointment(String patientName, String patientMobile, String timeSlot, HealthProfessional selectedDoctor) {
        this.patientName = patientName;
        this.patientMobile = patientMobile;
        this.timeSlot = timeSlot;
        this.selectedDoctor = selectedDoctor;
    }

    public void printAppointmentDetails() {
        System.out.println("=== Appointment Details ===");
        System.out.println("Patient Name: " + patientName);
        System.out.println("Patient Mobile: " + patientMobile);
        System.out.println("Time Slot: " + timeSlot);
        if (selectedDoctor != null) {
            System.out.println("Appointed Professional:");
            if (selectedDoctor instanceof GeneralPractitioner) {
                ((GeneralPractitioner) selectedDoctor).printHealthProfessionalDetails();
            } else if (selectedDoctor instanceof Surgeon) {
                ((Surgeon) selectedDoctor).printHealthProfessionalDetails();
            }
        }
        System.out.println("===========================");
    }

    public String getPatientMobile() {
        return patientMobile;
    }
}