package de.hbokae.hbjfxclinicapp;

import de.hbokae.hbjfxclinicapp.gui.controller.GuiController;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	@Override
	public void start(Stage primaryStage) throws Exception {
		GuiController.getInstance().setMainStage(primaryStage);
		GuiController.getInstance().openLogin();
	}
	
	
	public static void main(String[] args) {
		launch(args);
	}
}