package de.hbokae.hbjfxclinicapp.logic.service;

import de.hbokae.hbjfxclinicapp.logic.database.DbManager;
import de.hbokae.hbjfxclinicapp.logic.database.DoctorDao;
import de.hbokae.hbjfxclinicapp.model.Doctor;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Service class for managing doctors.
 * Provides methods to retrieve, add, update, and delete doctor records.
 * Connects to the database via DoctorDao.
 */
public class DoctorService {
	private DoctorDao doctorDao = new DoctorDao();
	private static final Logger LOGGER = Logger.getLogger(DoctorService.class.getName());
	/**
	 * Retrieves all doctors from the database.
	 * @return List of all doctors, or an empty list if an error occurs
	 */
	public List<Doctor> getAllDoctors( ) {
		try (Connection dbConnection= DbManager.getInstance().getConnection()){
			return doctorDao.getAllDoctors(dbConnection);
			
		}catch(SQLException e){
			LOGGER.log(Level.SEVERE,"Fehler beim Abrufen aller Ärzte", e);
			return new ArrayList<>();
		}
	}
	/**
	 * Retrieves a single doctor by its ID.
	 * @param id the doctor ID
	 * @return the doctor if found, or null if not found or error occurs
	 */
	public Doctor getDoctorById(int id) {
		try (Connection dbConnection=DbManager.getInstance().getConnection()){
			return doctorDao.getDoctorById(id, dbConnection);
			
		}catch (SQLException e){
			LOGGER.log(Level.SEVERE,"Fehler beim Abrufen des Arztes mit der ID:"+ id,e);
			return null;
		}
	}
	/**
	 * Add a new doctor to the database after validating its fields
	 * @param doctor the doctor to add
	 * @return true if the insertion was successful, false otherwise
	 */
	public  boolean addDoctor(Doctor doctor) {
		if (!isValid(doctor)) {
			return false;
		}
		try (Connection dbConnection=DbManager.getInstance().getConnection()){
			return doctorDao.insertDoctor(dbConnection,doctor);
		}catch(SQLException e){
			LOGGER.log(Level.SEVERE,"Fehler beim Hinzufügen eines neuen Arztes",e);
			return false;
		}
		
	}
	/**
	 * Updates an existing doctor in the database after validating it.
	 * @param doctor the doctor to update
	 * @return true if the update was successful, false otherwise
	 */
	public boolean updateDoctor(Doctor doctor) {
		if (!isValid (doctor)){
			return false;
		}
		try (Connection dbConnection=DbManager.getInstance().getConnection()){
			return doctorDao.updateDoctor(dbConnection,doctor);
		}catch(SQLException e){
			LOGGER.log(Level.SEVERE,"Fehler beim Aktualisieren des Arztes mit der ID: "+ doctor.getId(),e);
			return false;
		}
	}
	/**
	 * Deletes an doctor by its ID.
	 * @param id the ID of the doctor to delete
	 * @return true if deletion was successful, false otherwise
	 */
	public boolean deleteDoctor(int id) {
		try (Connection dbConnection=DbManager.getInstance().getConnection()){
			return doctorDao.deleteDoctor(dbConnection,id);
		}catch (SQLException e)
		{
			LOGGER.log(Level.SEVERE,"Fehler beim Löschen des Arztes mit der ID: "+ id,e);
			return false;
		}
	}
	private  boolean isValid(Doctor doctor) {
		return doctor != null &&
				doctor.getName() != null &&
				!doctor.getName().trim().isEmpty();
	}
	
}
