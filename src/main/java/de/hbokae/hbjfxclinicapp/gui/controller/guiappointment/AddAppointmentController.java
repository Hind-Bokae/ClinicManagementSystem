package de.hbokae.hbjfxclinicapp.gui.controller.guiappointment;

import de.hbokae.hbjfxclinicapp.gui.controller.GuiController;
import de.hbokae.hbjfxclinicapp.logic.service.AppointmentService;
import de.hbokae.hbjfxclinicapp.logic.service.DoctorService;
import de.hbokae.hbjfxclinicapp.logic.service.PatientService;
import de.hbokae.hbjfxclinicapp.model.Appointment;
import de.hbokae.hbjfxclinicapp.model.Doctor;
import de.hbokae.hbjfxclinicapp.model.Patient;
import de.hbokae.hbjfxclinicapp.model.enums.AppointmentStatus;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

/**
 * Controller class for managing AddAppointment dialog in the JavaFX GUI.
 * Handles the input,validation, and creation of new appointment.
 */
public class AddAppointmentController {
	@FXML private ComboBox <Patient> patientIdComboBox;
	@FXML private ComboBox<Doctor>   doctorIdComboBox;
	@FXML DatePicker datePicker;
	@FXML TextField           noteTextField;
	@FXML ComboBox<AppointmentStatus> statusComboBox;
	
	private AppointmentService appointmentService= new AppointmentService();
	private       Appointment   createdAppointment;
	private final DoctorService  doctorService  = new DoctorService();
	private final PatientService patientService = new PatientService();
	
	/**
	 * This method is called automatically when the FXML file is loaded.
	 * It initializes the combo boxes with available doctors, patients, and appointment statuses.
	 */
	@FXML
	public void initialize() {
		List<Doctor> doctors = doctorService.getAllDoctors();
		Doctor.refreshDoctor(doctors);
		doctorIdComboBox.setItems(FXCollections.observableList(doctors));
		List<Patient> patients = patientService.getAllPatients();
		Patient.refreshPatient(patients);
		patientIdComboBox.setItems(FXCollections.observableList(patients));

    	GuiController.fillAppointmentStatusComboBox(statusComboBox);
	}
	
	/**
	 * Called when the "Save" button is clicked.
	 * It collects all input data, validates it, and creates a new appointment.
	 * If successful, the window will be closed.
	 */
	@FXML
	private void saveInToAppointment() {
		Patient selectPatient = patientIdComboBox.getValue();
		Doctor selectDoctor = doctorIdComboBox.getValue();
		LocalDate localDate   = datePicker.getValue();
		String    note   = noteTextField.getText();
		AppointmentStatus status = statusComboBox.getSelectionModel().getSelectedItem();
		
		if(selectPatient ==null || selectDoctor == null || status == null || localDate == null || note == null || note.isBlank()) {
			showAlert("Bitte alle Felder ausfüllen!");
			return;
		}
		Date          date  =java.sql.Date.valueOf(localDate);
		Appointment newAppointment = new Appointment(
				date,
				selectPatient.getId(),
				selectDoctor.getId(),
				note,
				status);
			boolean newAppointmentToDb=appointmentService.addAppointment(newAppointment);
			if(newAppointmentToDb) {
				createdAppointment = newAppointment;
				((Stage) patientIdComboBox.getScene().getWindow()).close();
			}else  {
				showAlert("Fehler beim Hinzufügen des Termins zur Datenbank");
			}
	}
	/**
	 * Called when the "Cancel" button is clicked.
	 * It simply closes the window without saving anything.
	 */
	@FXML
	private void cancel() {
		((Stage) patientIdComboBox.getScene().getWindow()).close();
	}
	
	/**
	 * This method is used to return the created appointment
	 * to the controller that opened this window.
	 */
	public Appointment getCreatedAppointment() {
		return createdAppointment;
	}
	
	private void showAlert(String message) {
		Alert alert = new Alert(Alert.AlertType.WARNING);
		alert.setContentText(message);
		alert.showAndWait();
	}
	
}
