package de.hbokae.hbjfxclinicapp.gui.controller.guidoctor;

import de.hbokae.hbjfxclinicapp.gui.controller.GuiController;
import de.hbokae.hbjfxclinicapp.model.Doctor;
import de.hbokae.hbjfxclinicapp.model.enums.Specialization;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Controller class for managing EditDoctor dialog in the JavaFX GUI.
 * Handles Loading existing doctor data,editing fields , and saving updates.
 */
public class EditDoctorController {
	@FXML private       TextField                nameDoctor;
	@FXML private ComboBox<Specialization> specialtyComboBox;
	
	private Doctor doctor;
	private Doctor updeteDoctor;
	
	/**
	 * Called automatically when the window is loaded.
	 */
	@FXML
	public void initialize() {
		GuiController.fillSpecializationComboBox(specialtyComboBox);
	}
	
	/**
	 * Fills the form with the data of the doctor that is going to be edited.
	 * @param selecteddoctor the doctor to be edited
	 */
	public void setDoctor(Doctor selecteddoctor) {
		this.doctor = selecteddoctor;
		nameDoctor.setText(selecteddoctor.getName());
		specialtyComboBox.setValue(selecteddoctor.getSpecialization());
	}
	
	/**
	 * Called when the "Save" button is clicked.
	 * Updates the selected doctor with the new values and closes the window.
	 */
	@FXML
	private void saveDoctorInfo() {
		String name = nameDoctor.getText().trim();
		Specialization specialization = specialtyComboBox.getValue();
		if(name.isEmpty() || specialization == null){
			GuiController.showErrorAlert("Bitte füllen Sie alle Felder aus");
			return;
		}
		doctor.setName(name);
		doctor.setSpecialization(specialization);
		updeteDoctor=doctor;
		
		((Stage) nameDoctor.getScene().getWindow()).close();
	}
	
	/**
	 * Called when the "Cancel" button is clicked.
	 * It closes the window without saving any changes.
	 */
	@FXML
	private void cancelDoctorInfo() {
		((Stage) nameDoctor.getScene().getWindow()).close();
		
	}
	
	/**
	 * Returns the updated doctor to the parent controller.
	 */
	public Doctor getUpdeteDoctor() {
		return updeteDoctor;
	}




}
