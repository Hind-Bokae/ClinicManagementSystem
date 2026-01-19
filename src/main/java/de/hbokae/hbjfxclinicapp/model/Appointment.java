package de.hbokae.hbjfxclinicapp.model;

import de.hbokae.hbjfxclinicapp.model.enums.AppointmentStatus;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Appointment {
	//region 0. Konstanten
	private static final int DEFAULT_ID=-1;
	private static final String NOTES="noNoteYet";
	//endregion
	//region 1. Attribute
	int  id;
	Date date;
	int  patientId;
	int  doctorId;
	private String      note;
	private AppointmentStatus status;
	//endregion
	
	public Appointment()
	{
		this.id = DEFAULT_ID;
		this.date = new Date();
		this.patientId = DEFAULT_ID;
		this.doctorId = DEFAULT_ID;
		this.note = NOTES;
		this.status= AppointmentStatus.SCHEDULED;
		
	}
	public Appointment(Date date, int patientId, int doctorId, String note, AppointmentStatus status) {
		this();
		this.setDate(date);
		this.setPatientId(patientId);
		this.setDoctorId(doctorId);
		this.setNote(note);
		this.status = status;
		
	}
	public  Appointment(int id, Date date, int patientId, int  doctorId, String notes, AppointmentStatus status)
	{
		this();
		this.setId(id);
		this.setDate(date);
		this.setPatientId(patientId);
		this.setDoctorId(doctorId);
		this.setNote(notes);
		this.status=status;
		
	}
	//endregion
	//region 3. Getter und Setter
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public int getPatientId() {
		return patientId;
	}
	public void setPatientId(int patientId) {
		this.patientId = patientId;
	}
	public int getDoctorId() {
		return doctorId;
	}
	public void setDoctorId(int doctorId) {
		this.doctorId = doctorId;
	}
	public String getNote() {
		return note;
	}
	public void setNote(String notes) {
		if (notes != null) {
			this.note = notes;
		}
	}
	public AppointmentStatus getStatus() {
		return status;
	}
	public void setStatus(AppointmentStatus status) {
		this.status = status;
	}
	//endregion
	
	//region 4. toString
	@Override
	public String toString() {
		
		return "Appointment {id=" + id + ", date=" + date
				+ ", patientId=" + patientId + ", doctorId=" + doctorId
				+ ", notes=" + note + ", status=" + status + "}";
		
	}
	//endregion
	
}
