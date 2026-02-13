package healthcaremanagement;

import java.time.LocalDate;

public class Prescription {

	private String prescriptionId;
	private String medicines;
	private LocalDate date;

	public Prescription(String prescriptionId, String medicines) {
		this.prescriptionId = prescriptionId;
		this.medicines = medicines;
		this.date = LocalDate.now();
	}

	public String getPrescriptionId() {
		return prescriptionId;
	}

	public String getMedicines() {
		return medicines;
	}

	public LocalDate getDate() {
		return date;
	}
}
