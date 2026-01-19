package de.hbokae.hbjfxclinicapp.gui.controller;

import de.hbokae.hbjfxclinicapp.Main;
import de.hbokae.hbjfxclinicapp.model.enums.AppointmentStatus;
import de.hbokae.hbjfxclinicapp.model.enums.Gender;
import de.hbokae.hbjfxclinicapp.model.enums.Specialization;
import javafx.collections.FXCollections;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;
import javafx.scene.Scene;
/**
 * GuiController.java
 * Singleton controller class for handling scene navigation and GUI-related helper methods
 * in the JavaFX clinic application.
 */
public class GuiController
{
	//region 0. Konstanten
	
	private static final String LOGIN_TITLE = "Anmeldung";
	private static final String DASHBOARD_TITLE = "Haupt Menü";
	private static final String DASHBOARD_ARZT = "Arzt";
	private static final String DASHBOARD_PATIENT = "Patient";
	private static final String DASHBOARD_TERMIN = "Termin";
	
	
	private static final String LOGIN_FXML = "/de/hbokae/hbjfxclinicapp/login.fxml";
	private static final String DASHBOARD_FXML = "/de/hbokae/hbjfxclinicapp/dashboard.fxml";
	private static final String DASHBOARD_ARZT_FXML = "/de/hbokae/hbjfxclinicapp/doctor.fxml";
	private static final String DASHBOARD_PATIENT_FXML = "/de/hbokae/hbjfxclinicapp/patient.fxml";
	private static final String DASHBOARD_TERMIN_FXML = "/de/hbokae/hbjfxclinicapp/appointment.fxml";
	
	//endregion
	//region 1 Attribute
	private static GuiController instance;
	private        Stage         mainStage;
	//endregion
	
	//region 2. Konstruktor
	private GuiController() {
	}
	//endregion
	
	//region 3. Get Instance
	public static GuiController getInstance()
	{
		if(instance == null)
			instance = new GuiController();
		return instance;
	}
	
	//endregion
	
	//region 4. Getter und Setter
	public Stage getMainStage()
	{
		return mainStage;
	}
	public void setMainStage(Stage mainStage)
	{
		this.mainStage = mainStage;
	}
	//endregion
	
	//region 5. GUI
	public void openLogin() {
		this.openScene(LOGIN_FXML,LOGIN_TITLE);
	}
	public void openDashboard() {this.openScene(DASHBOARD_FXML, DASHBOARD_TITLE);}
	public void openDashboardArzt() {this.openScene(DASHBOARD_ARZT_FXML,DASHBOARD_ARZT);}
	public void openDashboardPatient() {this.openScene(DASHBOARD_PATIENT_FXML,DASHBOARD_PATIENT);}
	public void openDashboardTermin() {this.openScene(DASHBOARD_TERMIN_FXML,DASHBOARD_TERMIN);}
	private void openScene(String fxmlPath, String stageTitle) {
		try {
			FXMLLoader loader = new FXMLLoader(Main.class.getResource(fxmlPath));
			Scene scene = new Scene(loader.load(), 600, 500);
			this.mainStage.setTitle(stageTitle);
			this.mainStage.setScene(scene);
			this.mainStage.show();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	//endregion
	
	//region 6 ComboBox Methode und Alert Method
	public static void fillSpecializationComboBox(ComboBox<Specialization> specialtyComboBox) {
		specialtyComboBox.setItems(FXCollections.observableArrayList(Specialization.values()));
	}
	
	public static void fillGenderComboBox(ComboBox<Gender> genderComboBox) {
		genderComboBox.setItems(FXCollections.observableArrayList(Gender.values()));
	}
	
	public static void fillAppointmentStatusComboBox(ComboBox<AppointmentStatus> statusComboBox) {
		statusComboBox.setItems(FXCollections.observableArrayList(AppointmentStatus.values()));
	}
	
	public static void showErrorAlert(String message) {
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setTitle("Fehler");
		alert.setHeaderText(message);
		alert.showAndWait();
		
	}
	//endregion
}
