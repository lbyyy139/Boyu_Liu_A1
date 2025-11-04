public class HealthProfessional {
    private final int ID;
    private final String name;
    private final String department;

    public HealthProfessional() {
        this.ID = 0;
        this.name = "Unknown";
        this.department = "General";
    }

    public HealthProfessional(int ID, String name, String department) {
        this.ID = ID;
        this.name = name;
        this.department = department;
    }

    public void printDetails() {
        System.out.println("Health Professional ID: " + ID);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}