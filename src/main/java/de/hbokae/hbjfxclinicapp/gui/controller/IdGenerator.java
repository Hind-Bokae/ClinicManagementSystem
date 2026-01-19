package de.hbokae.hbjfxclinicapp.gui.controller;

public class IdGenerator {
	private static int doctorId = 0;
	private static int patientId = 0;
	private static int appointmentId = 0;
	
	public static int generateDoctorId() {
		doctorId++;
		return doctorId;
	}
	public static int generatePatientId() {
		patientId++;
		return patientId;
		
	}
	public static int generateAppointmentId() {
		appointmentId++;
		return appointmentId;
	}
}
