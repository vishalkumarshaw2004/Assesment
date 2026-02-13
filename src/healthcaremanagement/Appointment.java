package healthcaremanagement;

import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {

	private String appointmentId;
	private Patient patient;
	private Doctor doctor;
	private LocalDate date;
	private LocalTime time;

	public Appointment(String appointmentId, Patient patient, Doctor doctor, LocalDate date, LocalTime time) {

		this.appointmentId = appointmentId;
		this.patient = patient;
		this.doctor = doctor;
		this.date = date;
		this.time = time;
	}

	public String getAppointmentId() {
		return appointmentId;
	}

	public Patient getPatient() {
		return patient;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public LocalDate getDate() {
		return date;
	}

	public LocalTime getTime() {
		return time;
	}
}
