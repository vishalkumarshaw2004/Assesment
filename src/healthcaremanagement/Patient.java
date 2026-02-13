package healthcaremanagement;

import java.util.ArrayList;
import java.util.List;

public class Patient extends User {

	private List<Prescription> prescriptions = new ArrayList<>();
	private List<MedicalRecord> medicalRecords = new ArrayList<>();

	public Patient(String id, String name, String email, String password) {
		super(id, name, email, password);
	}

	public void addPrescription(Prescription p) {
		prescriptions.add(p);
	}

	public void addMedicalRecord(MedicalRecord r) {
		medicalRecords.add(r);
	}

	public List<Prescription> getPrescriptions() {
		return prescriptions;
	}

	public List<MedicalRecord> getMedicalRecords() {
		return medicalRecords;
	}

	@Override
	public void displayDashboard() {
		System.out.println("Patient dashboard");
	}
}
