package de.hbokae.hbjfxclinicapp.gui.controller.guipatient;

import de.hbokae.hbjfxclinicapp.gui.controller.GuiController;
import de.hbokae.hbjfxclinicapp.logic.service.PatientService;
import de.hbokae.hbjfxclinicapp.model.Patient;
import de.hbokae.hbjfxclinicapp.model.enums.Gender;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

/**
 * Controller class for managing AddPatient dialog in the JavaFX GUI.
 * Handles the input,validation, and creation of new patient.
 */
public class AddPatientController {
	@FXML private TextField namePatient;
	@FXML private Spinner<Integer>   agePatient;
	@FXML private TextField phonePatient;
	@FXML private ComboBox<Gender> genderComboBox;
	
	private PatientService patientService=new PatientService();
	private Patient createdPatient;
	
	/**
	 * This method is called automatically when the FXML file is loaded.
	 */
	@FXML
	public void initialize() {
		setupAgeSpinner();
		setupGenderComboBox();
	}
	
	/**
	 * Called when the "Save" button is clicked.
	 * It collects all input data, validates it, and creates a new patient.
	 * If successful, the window will be closed.
	 */
	@FXML
	private void savePatientInfo() {
		String name = namePatient.getText().trim();
		Gender gender = genderComboBox.getValue();
		String phone = phonePatient.getText().trim();
		int age = agePatient.getValue();
		if (!name.isEmpty() || !phone.isEmpty() || gender != null) {
			
			Patient patient = new Patient(name,age,gender,phone);
			boolean newPatientTodb=patientService.addPatient(patient);
			if(newPatientTodb){
				createdPatient=patient;
				((Stage) namePatient.getScene().getWindow()).close();
			}else {
				showAlert("Fehler beim Hinzufügen des Patientes zur Datenbank");
			}
			
		}else {
			showAlert("Bitte alle Felder ausfüllen!");
		}
		
	}
	
	/**
	 * Called when the "Cancel" button is clicked.
	 * It simply closes the window without saving anything.
	 */
	@FXML
	private void cancel() {
		((Stage) namePatient.getScene().getWindow()).close();
	}
	
	private void setupGenderComboBox() {
		GuiController.fillGenderComboBox(genderComboBox);
		genderComboBox.setValue(Gender.MALE);
	}
	
	private void setupAgeSpinner() {
		agePatient.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 150,25));
	}
	public Patient getCreatedPatient() {
		return createdPatient;
	}
	
	private void showAlert(String message) {
		Alert alert = new Alert(Alert.AlertType.WARNING);
		alert.setTitle("Warnung");
		alert.setHeaderText(null);
		alert.setContentText(message);
		alert.showAndWait();
	}
	
}
