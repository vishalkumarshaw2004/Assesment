package healthcaremanagement;

public class Admin extends User {

	public Admin(String id, String name, String email, String password) {
		super(id, name, email, password);
	}

	@Override
	public void displayDashboard() {
		System.out.println("Admin Dashboard");
	}
}
