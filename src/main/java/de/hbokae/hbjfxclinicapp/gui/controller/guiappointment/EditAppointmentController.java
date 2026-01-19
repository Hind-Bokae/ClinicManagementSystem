package de.hbokae.hbjfxclinicapp.gui.controller.guiappointment;

import de.hbokae.hbjfxclinicapp.gui.controller.GuiController;
import de.hbokae.hbjfxclinicapp.model.Appointment;
import de.hbokae.hbjfxclinicapp.model.Doctor;
import de.hbokae.hbjfxclinicapp.model.Patient;
import de.hbokae.hbjfxclinicapp.model.enums.AppointmentStatus;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.Date;

/**
 * Controller class for managing EditAppointment dialog in the JavaFX GUI.
 * Handles Loading existing appointment data,editing fields , and saving updates.
 */
public class EditAppointmentController {
	@FXML private ComboBox<Patient> patientIdComboBox;
	@FXML private ComboBox<Doctor>  doctorIdComboBox;
	@FXML DatePicker                  datePicker;
	@FXML TextField                   noteTextField;
	@FXML ComboBox<AppointmentStatus> statusComboBox;
	
	private Appointment appointment;
	private Appointment updateAppointment;
	private ObservableList<Patient> patients;
	private ObservableList<Doctor> doctors;
	
	/**
	 * Called automatically when the window is loaded.
	 * Loads all available patients, doctors, and appointment statuses into the UI controls.
	 */
	@FXML
	public void  initialize()
	{
		patients= FXCollections.observableArrayList(Patient.getAllPatients());
		doctors=FXCollections.observableArrayList(Doctor.getAllDoctors());
		patientIdComboBox.setItems(patients);
		doctorIdComboBox.setItems(doctors);
		GuiController.fillAppointmentStatusComboBox(statusComboBox);
	}
	
	/**
	 * Fills the form with the data of the appointment that is going to be edited.
	 * @param selectedAppointment the appointment to be edited
	 */
	public void setAppointment(Appointment selectedAppointment) {
		this.appointment = selectedAppointment;
		if(appointment != null)
		{
			Patient patientById= getPatientById(appointment.getPatientId());
			patientIdComboBox.setValue(patientById);
			
			Doctor doctorById = getDoctorById(appointment.getDoctorId());
			doctorIdComboBox.setValue(doctorById);
			
			datePicker.setValue(((java.sql.Date) appointment.getDate()).toLocalDate());
			
			noteTextField.setText(appointment.getNote());
			statusComboBox.setValue(appointment.getStatus());
		}
	}
	
	/**
	 * Returns a doctor object based on the given ID from the loaded list.
	 */
	private Doctor getDoctorById(int doctorId) {
		for (Doctor doctor : doctors) {
			if (doctor.getId() == doctorId) {
				return doctor;
			}
		}
		return null;
	}
	/**
	 * Returns a patient object based on the given ID from the loaded list.
	 */
	private Patient getPatientById(int patientId) {
		for(Patient patient:patients)
		{
			if(patient.getId()==patientId)
				return patient;
		}
		return null;
	}
	/**
	 * Called when the "Save" button is clicked.
	 * Updates the selected appointment with the new values and closes the window.
	 */
	@FXML
	private void saveInToAppointment()
	{
		Patient patient=patientIdComboBox.getValue();
		Doctor doctor=doctorIdComboBox.getValue();
		AppointmentStatus appointmentStatus=statusComboBox.getValue();
		String note =noteTextField.getText();
		Date   date =null;
		if (datePicker.getValue()!=null){
			date=java.sql.Date.valueOf(datePicker.getValue());
		}
		if(patient == null || doctor == null || appointmentStatus == null || note == null || date==null){
			return;
		}
		appointment.setStatus(appointmentStatus);
		appointment.setDate(date);
		appointment.setPatientId(patient.getId());
		appointment.setDoctorId(doctor.getId());
		appointment.setNote(note);
		updateAppointment=appointment;
		((Stage)datePicker.getScene().getWindow()).close();
	}
	
	/**
	 * Called when the "Cancel" button is clicked.
	 * It closes the window without saving any changes.
	 */
	@FXML
	private void cancel()
	{
		((Stage)datePicker.getScene().getWindow()).close();
	}
	
	/**
	 * Returns the updated appointment to the parent controller.
	 */
	public Appointment getUpdateAppointment() {
		return updateAppointment;
	}
}
