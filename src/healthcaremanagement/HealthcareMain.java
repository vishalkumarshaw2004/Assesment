package healthcaremanagement;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

import Exception.*;

public class HealthcareMain {

	private static Scanner sc = new Scanner(System.in);
	private static HealthcareService service = new HealthcareService();

	public static void main(String[] args) {

		while (true) {

			System.out.println("Digital Healthcare Platform");
			System.out.println("1. Admin Login");
			System.out.println("2. Patient Register");
			System.out.println("3. Patient Login");
			System.out.println("4. Doctor Login");
			System.out.println("5. Exit");

			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {

			case 1:
				adminMenu();
				break;

			case 2:
				registerPatient();
				break;

			case 3:
				patientMenu();
				break;

			case 4:
				doctorMenu();
				break;

			case 5:
				System.exit(0);

			default:
				System.out.println("Invalid Choice");
			}
		}
	}

	private static void adminMenu() {

		System.out.println("Admin ID:");
		String id = sc.nextLine();

		System.out.println("Password:");
		String pass = sc.nextLine();

		try {
			service.adminLogin(id, pass);
		} catch (InvalidUserException e) {
			System.out.println(e.getMessage());
			return;
		}

		while (true) {

			System.out.println("\n1. Add Doctor");
			System.out.println("2. Remove Doctor");
			System.out.println("3. Logout");

			int ch = sc.nextInt();
			sc.nextLine();

			switch (ch) {

			case 1:
				System.out.println("Doctor ID:");
				String did = sc.nextLine();

				System.out.println("Name:");
				String name = sc.nextLine();

				System.out.println("Email:");
				String email = sc.nextLine();

				System.out.println("Password:");
				String password = sc.nextLine();

				System.out.println("Specialization:");
				String spec = sc.nextLine();

				System.out.println("Experience:");
				int exp = sc.nextInt();
				sc.nextLine();

				service.addDoctor(did, name, email, password, spec, exp);
				break;

			case 2:
				System.out.println("Doctor ID:");
				String removeId = sc.nextLine();
				service.removeDoctor(removeId);
				break;

			case 3:
				service.logout();
				return;
			}
		}
	}

	private static void registerPatient() {

		System.out.println("Patient ID:");
		String id = sc.nextLine();

		System.out.println("Name:");
		String name = sc.nextLine();

		System.out.println("Email:");
		String email = sc.nextLine();

		System.out.println("Password:");
		String pass = sc.nextLine();

		service.registerPatient(id, name, email, pass);
	}

	private static void patientMenu() {

		System.out.println("Patient ID:");
		String id = sc.nextLine();

		System.out.println("Password:");
		String pass = sc.nextLine();

		try {
			service.patientLogin(id, pass);
		} catch (InvalidUserException e) {
			System.out.println(e.getMessage());
			return;
		}

		while (true) {

			System.out.println("1. Book Appointment");
			System.out.println("2. View Appointments");
			System.out.println("3. View Prescriptions");
			System.out.println("4. View Medical Records");
			System.out.println("5. Logout");

			int ch = sc.nextInt();
			sc.nextLine();

			switch (ch) {

			case 1:
				System.out.println("Appointment ID:");
				String appId = sc.nextLine();

				System.out.println("Doctor ID:");
				String docId = sc.nextLine();

				System.out.println("Date (yyyy-mm-dd):");
				LocalDate date = LocalDate.parse(sc.nextLine());

				System.out.println("Time (HH:mm):");
				LocalTime time = LocalTime.parse(sc.nextLine());

				try {
					service.bookAppointment(appId, docId, date, time);
				} catch (DoctorNotAvailableException e) {
					System.out.println(e.getMessage());
				}
				break;

			case 2:
				service.viewPatientAppointments();
				break;

			case 3:
				try {
					service.viewPrescriptions();
				} catch (MedicalRecordNotFoundException e) {
					System.out.println(e.getMessage());
				}
				break;

			case 4:
				try {
					service.viewMedicalRecords();
				} catch (MedicalRecordNotFoundException e) {
					System.out.println(e.getMessage());
				}
				break;

			case 5:
				service.logout();
				return;
			}
		}
	}

	private static void doctorMenu() {

		System.out.println("Doctor ID:");
		String id = sc.nextLine();

		System.out.println("Password:");
		String pass = sc.nextLine();

		try {
			service.doctorLogin(id, pass);
		} catch (InvalidUserException e) {
			System.out.println(e.getMessage());
			return;
		}

		while (true) {

			System.out.println("1. View Appointments");
			System.out.println("2. Add Prescription");
			System.out.println("3. Add Medical Record");
			System.out.println("4. Logout");

			int ch = sc.nextInt();
			sc.nextLine();

			switch (ch) {

			case 1:
				service.viewDoctorAppointments();
				break;

			case 2:
				System.out.println("Appointment ID:");
				String appId = sc.nextLine();

				System.out.println("Prescription ID:");
				String presId = sc.nextLine();

				System.out.println("Medicines:");
				String med = sc.nextLine();

				try {
					service.addPrescription(appId, presId, med);
				} catch (AppointmentNotFoundException e) {
					System.out.println(e.getMessage());
				}
				break;

			case 3:
				System.out.println("Appointment ID:");
				String appId2 = sc.nextLine();

				System.out.println("Record ID:");
				String recId = sc.nextLine();

				System.out.println("Diagnosis:");
				String diag = sc.nextLine();

				System.out.println("Notes:");
				String notes = sc.nextLine();

				try {
					service.addMedicalRecord(appId2, recId, diag, notes);
				} catch (AppointmentNotFoundException e) {
					System.out.println(e.getMessage());
				}
				break;

			case 4:
				service.logout();
				return;
			}
		}
	}
}
