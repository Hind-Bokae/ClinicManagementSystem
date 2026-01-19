package de.hbokae.hbjfxclinicapp.gui.controller.guidoctor;

import de.hbokae.hbjfxclinicapp.gui.controller.GuiController;
import de.hbokae.hbjfxclinicapp.logic.service.DoctorService;
import de.hbokae.hbjfxclinicapp.model.Doctor;
import de.hbokae.hbjfxclinicapp.model.enums.Specialization;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Controller class for managing AddDoctor dialog in the JavaFX GUI.
 * Handles the input,validation, and creation of new doctor
 */
public class AddDoctorController {
	
	@FXML private       TextField                nameDoctor;
	@FXML private ComboBox<Specialization> specialtyComboBox;
	
	private DoctorService doctorService= new DoctorService();
	private Doctor createdDoctor;
	
	/**
	 * This method is called automatically when the FXML file is loaded.
	 */
	@FXML
	public void initialize() {
		setupSpecializationComboBox();
	}
	
	/**
	 * Called when the "Save" button is clicked.
	 * It collects all input data, validates it, and creates a new doctor.
	 * If successful, the window will be closed.
	 */
	@FXML
	private void saveDoctorInfo() {
		String name = nameDoctor.getText().trim();
		Specialization specialty = specialtyComboBox.getValue();
		
		if (!name.isEmpty() && specialty != null) {
			//createdDoctor = new Doctor(IdGenerator.generateDoctorId(), name, specialty);
			Doctor newDoctor = new Doctor( name, specialty);
			boolean newDoctorToDb = doctorService.addDoctor(newDoctor);
			if (newDoctorToDb) {
				createdDoctor = newDoctor;
				Doctor.refreshDoctor(new DoctorService().getAllDoctors());
				((Stage) nameDoctor.getScene().getWindow()).close();
				
			}else  {
				showAlert("Fehler beim Hinzufügen des Arztes zur Datenbank");
			}
			
		} else {
			showAlert("Bitte alle Felder ausfüllen!");
		}
	}
	
	/**
	 * Called when the "Cancel" button is clicked.
	 * It simply closes the window without saving anything.
	 */
	@FXML
	private void cancel() {
		((Stage) nameDoctor.getScene().getWindow()).close();
	}
	
	/**
	 * This method is used to return the created doctor
	 * to the controller that opened this window.
	 */
	public Doctor getCreatedDoctor() {
		return createdDoctor;
	}
	
	private void setupSpecializationComboBox() {
		GuiController.fillSpecializationComboBox(specialtyComboBox);
		specialtyComboBox.setValue(Specialization.GENERAL);
	}
	private void showAlert(String Message) {
		Alert alert = new Alert(Alert.AlertType.WARNING);
		alert.setContentText(Message);
		alert.showAndWait();
	}
}
