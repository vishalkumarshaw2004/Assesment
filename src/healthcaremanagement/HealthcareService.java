package healthcaremanagement;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

import Exception.*;

public class HealthcareService {

	private Map<String, Patient> patients = new HashMap<>();
	private Map<String, Doctor> doctors = new HashMap<>();
	private List<Appointment> appointments = new ArrayList<>();
	private Set<String> specializations = new HashSet<>();

	private Admin admin = new Admin("1", "admin", "admin@gmail.com", "admin");

	private User loggedInUser;
	private String role;

	public void adminLogin(String id, String password) throws InvalidUserException {

		if (admin.getId().equals(id) && admin.authenticate(password)) {
			loggedInUser = admin;
			role = "ADMIN";
			admin.displayDashboard();
		} else {
			throw new InvalidUserException("Invalid Admin Credentials");
		}
	}

	public void patientLogin(String id, String password) throws InvalidUserException {

		Patient p = patients.get(id);

		if (p != null && p.authenticate(password)) {
			loggedInUser = p;
			role = "PATIENT";
			p.displayDashboard();
		} else {
			throw new InvalidUserException("Invalid Patient Credentials");
		}
	}

	public void doctorLogin(String id, String password) throws InvalidUserException {

		Doctor d = doctors.get(id);

		if (d != null && d.authenticate(password)) {
			loggedInUser = d;
			role = "DOCTOR";
			d.displayDashboard();
		} else {
			throw new InvalidUserException("Invalid Doctor Credentials");
		}
	}

	public void logout() {
		loggedInUser = null;
		role = null;
	}

	public boolean isLoggedIn() {
		return loggedInUser != null;
	}

	public void registerPatient(String id, String name, String email, String password) {

		if (patients.containsKey(id)) {
			System.out.println("Patient already exists");
			return;
		}

		patients.put(id, new Patient(id, name, email, password));
		System.out.println("Patient Registered Successfully");
	}

	public void addDoctor(String id, String name, String email, String password, String specialization,
			int experience) {

		if (!"ADMIN".equals(role)) {
			System.out.println("Only Admin can add doctor");
			return;
		}

		if (specializations.contains(specialization)) {
			System.out.println("Specialization must be unique");
			return;
		}

		doctors.put(id, new Doctor(id, name, email, password, specialization, experience));
		specializations.add(specialization);

		System.out.println("Doctor Added Successfully");
	}

	public void removeDoctor(String doctorId) {

		if (!"ADMIN".equals(role)) {
			System.out.println("Only Admin can remove doctor");
			return;
		}

		Doctor d = doctors.get(doctorId);

		if (d == null) {
			System.out.println("Doctor not found");
			return;
		}

		for (Appointment a : appointments) {
			if (a.getDoctor().getId().equals(doctorId)) {
				System.out.println("Doctor has appointments. Cannot remove.");
				return;
			}
		}

		specializations.remove(d.getSpecialization());
		doctors.remove(doctorId);

		System.out.println("Doctor Removed Successfully");
	}

	public void bookAppointment(String appId, String doctorId, LocalDate date, LocalTime time)
			throws DoctorNotAvailableException {

		if (!"PATIENT".equals(role)) {
			System.out.println("Only Patient can book appointment");
			return;
		}

		Doctor doctor = doctors.get(doctorId);

		if (doctor == null) {
			throw new DoctorNotAvailableException("Doctor not found");
		}

		for (Appointment a : appointments) {
			if (a.getDoctor().getId().equals(doctorId) && a.getDate().equals(date) && a.getTime().equals(time)) {

				throw new DoctorNotAvailableException("Doctor already booked");
			}
		}

		Patient patient = patients.get(loggedInUser.getId());
		appointments.add(new Appointment(appId, patient, doctor, date, time));

		System.out.println("Appointment Booked Successfully");
	}

	public void viewDoctorAppointments() {

		if (!"DOCTOR".equals(role)) {
			System.out.println("Only Doctor can view appointments");
			return;
		}

		for (Appointment a : appointments) {
			if (a.getDoctor().getId().equals(loggedInUser.getId())) {

				System.out.println("\nAppointment ID: " + a.getAppointmentId());
				System.out.println("Patient ID: " + a.getPatient().getId());
				System.out.println("Date: " + a.getDate());
				System.out.println("Time: " + a.getTime());
			}
		}
	}

	public void viewPatientAppointments() {

		if (!"PATIENT".equals(role)) {
			System.out.println("Only Patient can view appointments");
			return;
		}

		for (Appointment a : appointments) {
			if (a.getPatient().getId().equals(loggedInUser.getId())) {

				System.out.println("\nAppointment ID: " + a.getAppointmentId());
				System.out.println("Doctor ID: " + a.getDoctor().getId());
				System.out.println("Date: " + a.getDate());
				System.out.println("Time: " + a.getTime());
			}
		}
	}

	public void addPrescription(String appId, String presId, String medicines) throws AppointmentNotFoundException {

		if (!"DOCTOR".equals(role)) {
			System.out.println("Only Doctor can add prescription");
			return;
		}

		for (Appointment a : appointments) {
			if (a.getAppointmentId().equals(appId) && a.getDoctor().getId().equals(loggedInUser.getId())) {

				Prescription p = new Prescription(presId, medicines);
				a.getPatient().addPrescription(p);

				System.out.println("Prescription Added");
				return;
			}
		}

		throw new AppointmentNotFoundException("Appointment not found");
	}

	public void viewPrescriptions() throws MedicalRecordNotFoundException {

		if (!"PATIENT".equals(role)) {
			System.out.println("Only Patient can view prescriptions");
			return;
		}

		Patient patient = patients.get(loggedInUser.getId());

		if (patient.getPrescriptions().isEmpty()) {
			throw new MedicalRecordNotFoundException("No Prescriptions Found");
		}

		for (Prescription p : patient.getPrescriptions()) {

			System.out.println("\nPrescription ID: " + p.getPrescriptionId());
			System.out.println("Medicines: " + p.getMedicines());
			System.out.println("Date: " + p.getDate());
		}
	}

	public void addMedicalRecord(String appId, String recordId, String diagnosis, String notes)
			throws AppointmentNotFoundException {

		if (!"DOCTOR".equals(role)) {
			System.out.println("Only Doctor can add medical record");
			return;
		}

		for (Appointment a : appointments) {
			if (a.getAppointmentId().equals(appId) && a.getDoctor().getId().equals(loggedInUser.getId())) {

				MedicalRecord r = new MedicalRecord(recordId, diagnosis, notes);
				a.getPatient().addMedicalRecord(r);

				System.out.println("Medical Record Added");
				return;
			}
		}

		throw new AppointmentNotFoundException("Appointment not found");
	}

	public void viewMedicalRecords() throws MedicalRecordNotFoundException {

		if (!"PATIENT".equals(role)) {
			System.out.println("Only Patient can view records");
			return;
		}

		Patient patient = patients.get(loggedInUser.getId());

		if (patient.getMedicalRecords().isEmpty()) {
			throw new MedicalRecordNotFoundException("No Medical Records Found");
		}

		for (MedicalRecord r : patient.getMedicalRecords()) {

			System.out.println("\nRecord ID: " + r.getRecordId());
			System.out.println("Diagnosis: " + r.getDiagnosis());
			System.out.println("Notes: " + r.getNotes());
			System.out.println("Date: " + r.getDate());
		}
	}
}



