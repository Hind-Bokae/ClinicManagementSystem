package de.hbokae.hbjfxclinicapp.gui.dashboard;

import de.hbokae.hbjfxclinicapp.gui.controller.GuiController;
import javafx.fxml.FXML;

public class Dashboard {
	@FXML
	private void viewDoctorInfo() {
		GuiController.getInstance().openDashboardArzt();
	}
	@FXML
	private void viewPatientinfo() {
		GuiController.getInstance().openDashboardPatient();
	}
	@FXML
	private void viewAppointmentInfo() {
		GuiController.getInstance().openDashboardTermin();
	}
	@FXML
	private void logout() {
		GuiController.getInstance().openLogin();
	}
	
	
}
