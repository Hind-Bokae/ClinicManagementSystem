module de.hbokae.hbjfxclinicapp {
	requires transitive javafx.controls;
	requires transitive javafx.fxml;
	requires transitive javafx.graphics;
	requires transitive javafx.base;
	requires  java.sql;
	requires java.logging;
	
	
	opens de.hbokae.hbjfxclinicapp to javafx.fxml;
	exports de.hbokae.hbjfxclinicapp;
	
	opens de.hbokae.hbjfxclinicapp.model to javafx.base;
	exports de.hbokae.hbjfxclinicapp.model;
	
	
	exports de.hbokae.hbjfxclinicapp.gui.login;
	opens de.hbokae.hbjfxclinicapp.gui.login to javafx.fxml;
	exports de.hbokae.hbjfxclinicapp.gui.dashboard;
	opens de.hbokae.hbjfxclinicapp.gui.dashboard to javafx.fxml;
	
	exports de.hbokae.hbjfxclinicapp.gui.controller.guidoctor;
	opens de.hbokae.hbjfxclinicapp.gui.controller.guidoctor to javafx.fxml;
	
	exports de.hbokae.hbjfxclinicapp.gui.controller.guipatient;
	opens de.hbokae.hbjfxclinicapp.gui.controller.guipatient to javafx.fxml;
	exports de.hbokae.hbjfxclinicapp.gui.controller.guiappointment;
	opens de.hbokae.hbjfxclinicapp.gui.controller.guiappointment to javafx.fxml;
	
}