package healthcaremanagement;

public class Doctor extends User {

    private String specialization;
    private int experience;

    public Doctor(String id, String name, String email,
                  String password, String specialization, int experience) {
        super(id, name, email, password);
        this.specialization = specialization;
        this.experience = experience;
    }

    public String getSpecialization() {
        return specialization;
    }

    @Override
    public void displayDashboard() {
        System.out.println("Doctor Dashboard");
    }
}
