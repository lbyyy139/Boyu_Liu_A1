public class GeneralPractitioner extends HealthProfessional {
    private final int maxPatientsPerDay;

    public GeneralPractitioner() {
        super();
        this.maxPatientsPerDay = 20;
    }

    public GeneralPractitioner(int ID, String name, String department, int maxPatientsPerDay) {
        super(ID, name, department);
        this.maxPatientsPerDay = maxPatientsPerDay;
    }

    public void printHealthProfessionalDetails() {
        System.out.println("=== General Practitioner Details ===");
        System.out.println("Health Professional Type: General Practitioner");
        super.printDetails();
        System.out.println("Max Patients Per Day: " + maxPatientsPerDay);
        System.out.println("-----------------------------------");
    }
}