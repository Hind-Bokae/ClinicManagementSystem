package de.hbokae.hbjfxclinicapp.gui.login;

import de.hbokae.hbjfxclinicapp.gui.controller.GuiController;
import de.hbokae.hbjfxclinicapp.logic.database.UserDao;
import de.hbokae.hbjfxclinicapp.logic.service.UserService;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;

public class Login {
	
	@FXML
	private TextField usernameInput;
	
	@FXML
	private PasswordField passwordInput;
	
	@FXML
	private void login() {
		String username = usernameInput.getText();
		String password = passwordInput.getText();
		if (username.isEmpty() || password.isEmpty()) {
			showAlertEmptyLoginDate();
			return;
		}
		//DB
		UserService userService = new UserService();
		if(userService.authenticateUser(username, password)) {
			GuiController.getInstance().openDashboard();
		}else {
			showAlert("Benutzername oder Passwort ist ungültig", Alert.AlertType.ERROR);
			
		}
	}
	
	private void showAlertEmptyLoginDate() {
		Alert alert = new Alert(Alert.AlertType.WARNING);
		alert.setTitle("Anmeldung fehlgeschlagen");
		alert.setHeaderText("Eingabefelder sind leer");
		alert.setContentText("Benutzername und Passwort dürfen nicht leer sein.");
		alert.showAndWait();
		
	}
	
	// Clear the input fields
	@FXML
	private void cancel() {
		usernameInput.clear();
		passwordInput.clear();
		System.exit(0);
	}
	
	private void showAlert(String message, Alert.AlertType type) {
		Alert alert = new Alert(type);
		alert.setHeaderText(null);
		alert.setContentText(message);
		alert.showAndWait();
	}
}