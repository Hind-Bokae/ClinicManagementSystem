package de.hbokae.hbjfxclinicapp.gui.controller.guiappointment;


import de.hbokae.hbjfxclinicapp.gui.controller.GuiController;
import de.hbokae.hbjfxclinicapp.logic.service.AppointmentService;
import de.hbokae.hbjfxclinicapp.logic.service.DoctorService;
import de.hbokae.hbjfxclinicapp.logic.service.PatientService;
import de.hbokae.hbjfxclinicapp.model.Appointment;
import de.hbokae.hbjfxclinicapp.model.Doctor;
import de.hbokae.hbjfxclinicapp.model.Patient;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.security.AllPermission;
import java.util.Date;
import java.util.List;

/**
 * Controller class for managing appointments in the JavaFX GUI.
 * Handles displaying, adding, editing, and deleting appointments in a TableView.
 */
public class AppointmentsController {
	@FXML private TableView<Appointment>            appointmentsTable;
	@FXML private TableColumn<Appointment, Integer> idColumn;
	@FXML private TableColumn<Appointment, String> patientIdColumn;
	@FXML private TableColumn<Appointment, String> doctorIdColumn;
	@FXML private  TableColumn<Appointment, Date>          dateColumn;
	@FXML private TableColumn<Appointment, String>      noteColumn;
	@FXML private TableColumn<Appointment, String>      statusColumn;
	
	private final AppointmentService          appointmentService = new AppointmentService();
	private final ObservableList<Appointment> appointmentslist   = FXCollections.observableArrayList();
	// Column for displaying row numbers
	TableColumn<Appointment, Number> indexColumn = new TableColumn<>("Nummer");
	
	/**
	 * Initializes the table view with column mappings and loads all appointments.
	 * Called automatically by the FXML loader after the FXML file has been loaded.
	 */
	@FXML
	public void initialize() {
		Doctor.refreshDoctor(new DoctorService().getAllDoctors());
		Patient.refreshPatient(new PatientService().getAllPatients());
		appointmentsTable.getColumns().add(0,indexColumn);
		idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
		idColumn.setVisible(false);
		indexColumn.setCellValueFactory(con->
				new ReadOnlyObjectWrapper<>(appointmentsTable.getItems().indexOf(con.getValue())+1));
		indexColumn.setSortable(false);
		//patientIdColumn.setCellValueFactory(new PropertyValueFactory<>("patientId"));
		//doctorIdColumn.setCellValueFactory(new PropertyValueFactory<>("doctorId"));
		patientIdColumn.setCellValueFactory(cellData->
		{int patientId=cellData.getValue().getPatientId();
		Patient patient=Patient.getAllPatientById(patientId);
		String patientName=(patient!= null) ? patient.getName() : "Unbekannt";
		return new ReadOnlyObjectWrapper<>(patientName);
		});
		doctorIdColumn.setCellValueFactory(cellData->
		{int   doctorId =cellData.getValue().getDoctorId();
		Doctor doctor   =Doctor.getAllDoctorById(doctorId);
		return new ReadOnlyObjectWrapper<>(doctor!=null?doctor.getName():"Unbekannt");
		});
		dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
		noteColumn.setCellValueFactory(new PropertyValueFactory<>("note"));
		statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
		appointmentslist.setAll(appointmentService.getAllAppointments());
		appointmentsTable.setItems(appointmentslist);
	}
	
	/**
	 * Opens a new window to add a new appointment.
	 * After the appointment is created, the table is reloaded.
	 */
	@FXML
	private void addAppointment() {
		try {
			FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/de/hbokae/hbjfxclinicapp/addAppointment.fxml"));
			Stage      stage      = new Stage();
			stage.setScene(new Scene(fxmlLoader.load()));
			stage.setTitle("Termin Hinzufügen");
			stage.showAndWait();
			
			AddAppointmentController addNewAppointment = fxmlLoader.getController();
			Appointment              newAppointment    = addNewAppointment.getCreatedAppointment();
			if (newAppointment != null) {
				reloadAppointment();
			}
		} catch (IOException e) {
			showExceptionAlert(e);
		}
	}
	
	/**
	 * Opens a window to edit the selected appointment.
	 * If updated successfully, the table is reloaded.
	 */
	@FXML
	private void editAppointment() {
		Appointment selectAppointment = appointmentsTable.getSelectionModel().getSelectedItem();
		if (selectAppointment == null) {
			showAlert("Bitte wählen Sie einen Termin aus!");
			return;
		}
		try {
			FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/de/hbokae/hbjfxclinicapp/editAppointment.fxml"));
			Stage stage = new Stage();
			stage.setScene(new Scene(fxmlLoader.load()));
			stage.setTitle("Termin Bearbeiten");
			EditAppointmentController editAppointment = fxmlLoader.getController();
			editAppointment.setAppointment(selectAppointment);
			stage.showAndWait();
			
			Appointment updatedInfoAppointment= editAppointment.getUpdateAppointment();
			if (updatedInfoAppointment != null) {
				boolean isUpdate = appointmentService.updateAppointment(updatedInfoAppointment);
				if(isUpdate) {
					reloadAppointment();
				}
			}
		} catch (IOException e) {
			showExceptionAlert(e);
		}
	}
	
	/**
	 * Deletes the selected appointment after user confirmation.
	 */
	@FXML
	private void deleteAppointment() {
		Appointment selectAppointmentToDelete = appointmentsTable.getSelectionModel().getSelectedItem();
		
		if (selectAppointmentToDelete == null) {
			showAlert("Bitte wählen Sie einen Termin aus!");
			return;
		}
		//Bestätigungsdialog anzeigen
		Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
		confirmationAlert.setTitle("Löschbestätigung");
		confirmationAlert.setHeaderText(null);
		confirmationAlert.setContentText("Sind Sie sicher! dass Sie den ausgewählten Termin löschen möchten?");
		
		//Auf Benutzerantwort warten
		confirmationAlert.showAndWait().ifPresent(response -> {
			if (response == ButtonType.OK) {
				boolean isDeleted = appointmentService.deleteAppointment(selectAppointmentToDelete.getId());
				if(isDeleted) {
					reloadAppointment();
					Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
					successAlert.setTitle("Erfolgreich gelöscht");
					successAlert.setHeaderText(null);
					successAlert.setContentText("Der Termin wurde erfolgreich gelöscht!");
					successAlert.showAndWait();
				}else  {
					showAlert("Fehler beim löschen des Termins!");
				}
			}else{
				Alert cancelAlert = new Alert(Alert.AlertType.INFORMATION);
				cancelAlert.setTitle("Löschen abgebrochen");
				cancelAlert.setHeaderText(null);
				cancelAlert.setContentText("Der Löschvorgang wurde abgebrochen!");
				cancelAlert.showAndWait();
			}
		});
	}
	
	/**
	 * Navigates back to the main dashboard.
	 */
	@FXML
	private void backToDashboard() {
		GuiController.getInstance().openDashboard();
	}
	
	/**
	 * Reloads all appointments from the database and refreshes the table.
	 */
	private void reloadAppointment() {
		Doctor.refreshDoctor(new DoctorService().getAllDoctors());
		Patient.refreshPatient(new PatientService().getAllPatients());
		appointmentslist.clear();
		appointmentslist.addAll(appointmentService.getAllAppointments());
	}
	
	/**
	 * Shows a warning alert with the given message.
	 * @param message the message to display
	 */
	private void showAlert(String message) {
		Alert alert = new Alert(Alert.AlertType.WARNING);
		alert.setTitle("Fehler");
		alert.setContentText(message);
		alert.showAndWait();
	}
	
	/**
	 * Shows an error alert for unexpected exceptions.
	 * @param e the IOException that occurred
	 */
	private void showExceptionAlert(IOException e) {
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setTitle("Ein Fehler ist aufgetreten");
		alert.setHeaderText("Ein unerwarteter Fehler");
		alert.setContentText(e.getMessage());
		alert.showAndWait();
	}
}
