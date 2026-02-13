package healthcaremanagement;

public abstract class User {

	protected String id;
	protected String name;
	protected String email;
	protected String password;

	public User(String id, String name, String email, String password) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
	}

	public String getId() {
		return id;
	}

	public boolean authenticate(String password) {
		return this.password.equals(password);
	}

	public abstract void displayDashboard();
}
