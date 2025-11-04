public class Surgeon extends HealthProfessional {
    private final String specialty;
    private final boolean availableForEmergency;

    public Surgeon() {
        super();
        this.specialty = "General Surgery";
        this.availableForEmergency = true;
    }

    public Surgeon(int ID, String name, String department, String specialty, boolean availableForEmergency) {
        super(ID, name, department);
        this.specialty = specialty;
        this.availableForEmergency = availableForEmergency;
    }

    public void printHealthProfessionalDetails() {
        System.out.println("=== Surgeon Details ===");
        System.out.println("Health Professional Type: Surgeon");
        super.printDetails();
        System.out.println("Specialty: " + specialty);
        System.out.println("Available for Emergency: " + (availableForEmergency ? "Yes" : "No"));
        System.out.println("-----------------------------------");
    }
}