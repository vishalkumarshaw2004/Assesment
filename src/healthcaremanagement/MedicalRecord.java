package healthcaremanagement;

import java.time.LocalDate;

public class MedicalRecord {

	private String recordId;
	private String diagnosis;
	private String notes;
	private LocalDate date;

	public MedicalRecord(String recordId, String diagnosis, String notes) {

		this.recordId = recordId;
		this.diagnosis = diagnosis;
		this.notes = notes;
		this.date = LocalDate.now();
	}

	public String getRecordId() {
		return recordId;
	}

	public String getDiagnosis() {
		return diagnosis;
	}

	public String getNotes() {
		return notes;
	}

	public LocalDate getDate() {
		return date;
	}
}
