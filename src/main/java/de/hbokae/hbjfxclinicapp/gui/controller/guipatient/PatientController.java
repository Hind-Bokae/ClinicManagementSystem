package de.hbokae.hbjfxclinicapp.gui.controller.guipatient;

import de.hbokae.hbjfxclinicapp.gui.controller.GuiController;
import de.hbokae.hbjfxclinicapp.logic.service.PatientService;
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

/**
 * Controller class for managing patients in the JavaFX GUI.
 * Handles displaying, adding, editing, and deleting patients in a TableView.
 */
public class PatientController {
	@FXML private TableView<Patient>         patientInfo;
	@FXML private TableColumn<Patient, Long> idColumn;
	@FXML private TableColumn<Patient, String> nameColumn;
	@FXML private TableColumn<Patient, String> genderColumn;
	@FXML private TableColumn<Patient, Integer> ageColumn;
	@FXML private TableColumn<Patient, String> phoneColumn;
	
	private final PatientService patientService= new PatientService();
	private final ObservableList<Patient> patientList = FXCollections.observableArrayList();
	TableColumn<Patient, Number> indexColumn=new TableColumn<>("Nummer");
	
	/**
	 * Initializes the table view with column mappings and loads all patients.
	 * Called automatically by the FXML loader after the FXML file has been loaded.
	 */
	@FXML
	public void initialize() {
		patientInfo.getColumns().add(0,indexColumn);
		idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
		idColumn.setVisible(false);
		indexColumn.setCellValueFactory(con->
				new ReadOnlyObjectWrapper<>(patientInfo.getItems().indexOf(con.getValue())+1));
		indexColumn.setSortable(false);
		nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
		genderColumn.setCellValueFactory(new PropertyValueFactory<>("gender") );
		ageColumn.setCellValueFactory(new PropertyValueFactory<>("age"));
		phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
		//patientList.addAll(DataFactory.getTestPatients());
		
		patientList.addAll(patientService.getAllPatients());
		patientInfo.setItems(patientList);
	}
	/**
	 * Opens a new window to add a new patient.
	 * After the patient is created, the table is reloaded.
	 */
	@FXML
	private void addPatient() {
		try {
			FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/de/hbokae/hbjfxclinicapp/addPatient.fxml"));
			Stage      stage      = new Stage();
			stage.setScene(new Scene(fxmlLoader.load()));
			stage.setTitle("Patient Hinzufügen");
			stage.showAndWait();
			
			AddPatientController addNewPatient = fxmlLoader.getController();
			Patient              newPatient = addNewPatient.getCreatedPatient();
			if (newPatient != null) {
				reloadPatients();
			}
		} catch (IOException e) {
			showExceptionAlert(e);
		}
	}
	
	/**
	 * Opens a window to edit the selected patient.
	 * If updated successfully, the table is reloaded.
	 */
	@FXML
	private void editPatient() {
		Patient selectPatient = patientInfo.getSelectionModel().getSelectedItem();
		if (selectPatient == null) {
			showAlert("Bitte wählen Sie einen Patient aus!");
			return;
		}
		try {
			FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/de/hbokae/hbjfxclinicapp/editPatient.fxml"));
			Stage stage = new Stage();
			stage.setScene(new Scene(fxmlLoader.load()));
			stage.setTitle("Patient Bearbeiten");
			
			EditPatientController editSelectedPatient = fxmlLoader.getController();
			editSelectedPatient.setPatient(selectPatient);
			stage.showAndWait();
			Patient updateInfoPatient =editSelectedPatient.getUpdatePatient();
			if (updateInfoPatient != null) {
				boolean isUpdated = patientService.updatePatient(updateInfoPatient);
				if (isUpdated) {
					reloadPatients();
				}
			}
		} catch (IOException e) {
			showExceptionAlert(e);
		}
	}
	
	/**
	 * Deletes the selected patient after user confirmation.
	 */
	@FXML
	private void deletePatient() {
		Patient selectPatientToDelete = patientInfo.getSelectionModel().getSelectedItem();
		if (selectPatientToDelete == null) {
			showAlert("Bitte wählen Sie einen Patient aus!");
			return;
		}
		//Bestätigungsdialog anzeigen
		Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
		confirmationAlert.setTitle("Löschbestätigung");
		confirmationAlert.setHeaderText(null);
		confirmationAlert.setContentText("Sind Sie sicher! dass Sie den ausgewählten Patient löschen möchten?");
		
		//Auf Benutzerantwort warten
		confirmationAlert.showAndWait().ifPresent(response -> {
			if (response == ButtonType.OK) {
				boolean isDeleted = patientService.deletePatient(selectPatientToDelete.getId());
				if(isDeleted) {
					reloadPatients();
					Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
					successAlert.setTitle("Erfolgreich gelöscht");
					successAlert.setHeaderText(null);
					successAlert.setContentText("Der Patient wurde erfolgreich gelöscht!");
					successAlert.showAndWait();
				}else  {
					showAlert("Fehler beim löschen des Patients!");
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
	private void backToDashboard()   {
		GuiController.getInstance().openDashboard();
	}
	
	/**
	 * Reloads all patients from the database and refreshes the table.
	 */
	private void reloadPatients() {
		Patient.refreshPatient(new PatientService().getAllPatients());
		patientList.clear();
		patientList.addAll(patientService.getAllPatients());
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
