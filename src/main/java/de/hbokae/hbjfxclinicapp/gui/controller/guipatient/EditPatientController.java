package de.hbokae.hbjfxclinicapp.gui.controller.guipatient;

import de.hbokae.hbjfxclinicapp.gui.controller.GuiController;
import de.hbokae.hbjfxclinicapp.model.Patient;
import de.hbokae.hbjfxclinicapp.model.enums.Gender;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Controller class for managing EditPatient dialog in the JavaFX GUI.
 * Handles Loading existing patient data,editing fields , and saving updates.
 */
public class EditPatientController {
	@FXML private TextField namePatient;
	@FXML private Spinner<Integer>   agePatient;
	@FXML private       TextField phonePatient;
	@FXML private ComboBox<Gender> genderComboBox;
	
	private Patient patient;
	private Patient updatePatient;
	
	/**
	 * Called automatically when the window is loaded.
	 */
	@FXML
	public void initialize() {
		
		GuiController.fillGenderComboBox(genderComboBox);
	}
	
	/**
	 * Fills the form with the data of the patient that is going to be edited.
	 * @param selectedPatient the patient to be edited
	 */
	public void setPatient(Patient selectedPatient) {
		this.patient = selectedPatient;
		namePatient.setText(selectedPatient.getName());
		phonePatient.setText(selectedPatient.getPhoneNumber());
		genderComboBox.setValue(selectedPatient.getGender());
		agePatient.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1,150,selectedPatient.getAge()));
	}
	
	/**
	 * Called when the "Save" button is clicked.
	 * Updates the selected patient with the new values and closes the window.
	 */
	@FXML
	private void savePatientInfo() {
		String name = namePatient.getText();
		int age = agePatient.getValue();
		Gender gender = genderComboBox.getValue();
		String phone = phonePatient.getText();
		if(name.isEmpty() || age==0 || gender==null || phone.isEmpty()) {
			GuiController.showErrorAlert("Bitte füllen Sie alle Felder aus");
			return;
		}
		patient.setName(name);
		patient.setAge(age);
		patient.setGender(gender);
		patient.setPhoneNumber(phone);
		updatePatient=patient;
		((Stage) namePatient.getScene().getWindow()).close();
	}
	
	/**
	 * Called when the "Cancel" button is clicked.
	 * It closes the window without saving any changes.
	 */
	@FXML
	private void cancelPatientInfo() {
		((Stage) namePatient.getScene().getWindow()).close();
	}
	
	/**
	 * Returns the updated patient to the parent controller.
	 */
	public Patient getUpdatePatient() {
		return updatePatient;
	}
	
}
