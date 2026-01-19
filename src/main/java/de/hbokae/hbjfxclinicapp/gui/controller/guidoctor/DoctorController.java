package de.hbokae.hbjfxclinicapp.gui.controller.guidoctor;

import de.hbokae.hbjfxclinicapp.gui.controller.GuiController;
import de.hbokae.hbjfxclinicapp.logic.service.DoctorService;
import de.hbokae.hbjfxclinicapp.model.Doctor;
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
 * Controller class for managing doctors in the JavaFX GUI.
 * Handles displaying, adding, editing, and deleting appointments in a TableView.
 */
public class DoctorController {
	
	@FXML private TableView<Doctor>           doctorInfo;
	@FXML private TableColumn<Doctor, Number> idColumn;
	@FXML private TableColumn<Doctor, String> nameColumn;
	@FXML private TableColumn<Doctor, String> specialtyColumn;
	
	private final DoctorService          doctorService =new DoctorService();
	private final ObservableList<Doctor> doctorList    = FXCollections.observableArrayList();
	// Column for displaying row numbers
	TableColumn<Doctor, Number> indexColumn = new TableColumn<>("Nummer");
	
	/**
	 * Initializes the table view with column mappings and loads all doctors.
	 * Called automatically by the FXML loader after the FXML file has been loaded.
	 */
	@FXML
	public void initialize() {
		doctorInfo.getColumns().add(0,indexColumn);
		idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
		idColumn.setVisible(false);
		indexColumn.setCellValueFactory(col->
				new ReadOnlyObjectWrapper<>(doctorInfo.getItems().indexOf(col.getValue())+1));
		indexColumn.setSortable(false);
		nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
		specialtyColumn.setCellValueFactory(new PropertyValueFactory<>("specialization") );
		//doctorList.addAll(DataFactory.getTestDoctors());
		doctorList.addAll(doctorService.getAllDoctors());
		doctorInfo.setItems(doctorList);
	}
	/**
	 * Opens a new window to add a new doctor.
	 * After the appointment is created, the table is reloaded.
	 */
	@FXML
	private void addDoctor() {
		try {
			FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/de/hbokae/hbjfxclinicapp/addDoctor.fxml"));
			Stage      stage  = new Stage();
			stage.setScene(new Scene(fxmlLoader.load()));
			stage.setTitle("Arzt Hinzufügen");
			stage.showAndWait();
			
			AddDoctorController addNewDoctor = fxmlLoader.getController();
			Doctor              newDoctor = addNewDoctor.getCreatedDoctor();
			if(newDoctor != null) {
				reloadDoctors();
			}
		} catch (IOException e) {
			showExceptionAlert(e);
		}
	}
	
	/**
	 * Opens a window to edit the selected doctor.
	 * If updated successfully, the table is reloaded.
	 */
	@FXML
	private void editDoctor() {
		Doctor selectDoctor = doctorInfo.getSelectionModel().getSelectedItem();
		if (selectDoctor == null) {
			showAlert("Bitte wählen Sie einen Arzt aus!");
			return;
		}
		try {
			FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/de/hbokae/hbjfxclinicapp/editDoctor.fxml"));
			Stage stage = new Stage();
			stage.setScene(new Scene(fxmlLoader.load()));
			stage.setTitle("Arzt Bearbeiten");
			EditDoctorController editDoctor = fxmlLoader.getController();
			editDoctor.setDoctor(selectDoctor);
			stage.showAndWait();
			
			Doctor updatedInfoDoctor = editDoctor.getUpdeteDoctor();
			if(updatedInfoDoctor != null) {
				boolean isUpdated = doctorService.updateDoctor(updatedInfoDoctor);
				if(isUpdated) {
					reloadDoctors();
				}
			}
		} catch (IOException e) {
			showExceptionAlert(e);
		}
	}
	
	/**
	 * Deletes the selected doctor after user confirmation.
	 */
	@FXML
	private void deleteDoctor() {
		Doctor selectDoctorToDelete = doctorInfo.getSelectionModel().getSelectedItem();
		if (selectDoctorToDelete == null) {
			showAlert("Bitte wählen Sie einen Arzt aus!");
			return;
		}
		//Bestätigungsdialog anzeigen
		Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
		confirmationAlert.setTitle("Löschbestätigung");
		confirmationAlert.setHeaderText(null);
		confirmationAlert.setContentText("Sind Sie sicher! dass Sie den ausgewählten Arzt löschen möchten?");
		
		//Auf Benutzerantwort warten
		confirmationAlert.showAndWait().ifPresent(response -> {
			if (response == ButtonType.OK) {
				boolean isDeleted = doctorService.deleteDoctor(selectDoctorToDelete.getId());
				if(isDeleted) {
					reloadDoctors();
					Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
					successAlert.setTitle("Erfolgreich gelöscht");
					successAlert.setHeaderText(null);
					successAlert.setContentText("Der Arzt wurde erfolgreich gelöscht!");
					successAlert.showAndWait();
				}else  {
					showAlert("Fehler beim löschen des Arzts!");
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
	 * Reloads all doctors from the database and refreshes the table.
	 */
	private void reloadDoctors() {
		doctorList.clear();
		doctorList.addAll(doctorService.getAllDoctors());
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
