package de.hbokae.hbjfxclinicapp.logic.service;

import de.hbokae.hbjfxclinicapp.logic.database.DbManager;
import de.hbokae.hbjfxclinicapp.logic.database.PatientDao;
import de.hbokae.hbjfxclinicapp.model.Patient;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Service class for managing patients.
 * Provides methods to retrieve, add, update, and delete patient records.
 * Connects to the database via PatientsDao.
 */
public class PatientService {
	
	private PatientDao patientDao = new PatientDao();
	private static Logger LOGGER = Logger.getLogger(PatientService.class.getName());
	/**
	 * Retrieves all patients from the database.
	 * @return List of all patients, or an empty list if an error occurs
	 */
	public List<Patient> getAllPatients( ) {
		try (Connection dbConnection= DbManager.getInstance().getConnection()){
			return patientDao.getAllPatients(dbConnection);
			
		}catch(SQLException e){
			LOGGER.log(Level.SEVERE,"Fehler beim Abrufen aller Patients",e);
			return new ArrayList<>();
		}
	}
	/**
	 * Retrieves a single patient by its ID.
	 * @param id the patient ID
	 * @return the patient if found, or null if not found or error occurs
	 */
	public Patient getPatientById(int id) {
		try (Connection dbConnection=DbManager.getInstance().getConnection()){
			return patientDao.getPatientById(id, dbConnection);
			
		}catch (SQLException e){
			LOGGER.log(Level.SEVERE,"Fehler beim Abrufen des Patients mit der ID:"+ id,e);
			return null;
		}
	}
	/**
	 * Add a new patient to the database after validating its fields
	 * @param patient the patient to add
	 * @return true if the insertion was successful, false otherwise
	 */
	public  boolean addPatient(Patient patient) {
		if (!isValid(patient)) {
			return false;
		}
		try (Connection dbConnection=DbManager.getInstance().getConnection()){
			return patientDao.insertPatient(dbConnection,patient);
		}catch(SQLException e){
			LOGGER.log(Level.SEVERE,"Fehler beim Hinzufügen eines neuen Patients",e);
			return false;
		}
		
	}
	/**
	 * Updates an existing patient in the database after validating it.
	 * @param patient the patient to update
	 * @return true if the update was successful, false otherwise
	 */
	public boolean updatePatient(Patient patient) {
		if (!isValid(patient)){
			return false;
		}
		try (Connection dbConnection=DbManager.getInstance().getConnection()){
			return patientDao.updatePatient(dbConnection,patient);
		}catch(SQLException e){
			LOGGER.log(Level.SEVERE,"Fehler beim Aktualisieren des Patients mit der ID: "+ patient.getId(),e);
			return false;
		}
	}
	/**
	 * Deletes an patient by its ID.
	 * @param id the ID of the patient to delete
	 * @return true if deletion was successful, false otherwise
	 */
	public boolean deletePatient(int id) {
		try (Connection dbConnction=DbManager.getInstance().getConnection()){
			return patientDao.deletePatient(dbConnction,id);
		}catch (SQLException e)
		{
			LOGGER.log(Level.SEVERE,"Fehler beim Löschen des Patients mit der ID: "+ id,e);
			return false;
		}
	}
	
	private boolean isValid(Patient patient) {
		return patient != null &&
				patient.getName() != null &&
				!patient.getName().trim().isEmpty();
	}
}
