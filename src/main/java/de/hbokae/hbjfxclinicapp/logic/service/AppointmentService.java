package de.hbokae.hbjfxclinicapp.logic.service;

import de.hbokae.hbjfxclinicapp.logic.database.AppointmentDao;
import de.hbokae.hbjfxclinicapp.logic.database.DbManager;
import de.hbokae.hbjfxclinicapp.model.Appointment;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Service class for managing appointments.
 * Provides methods to retrieve, add, update, and delete appointment records.
 * Connects to the database via AppointmentDao.
 */
public class AppointmentService {
	private final AppointmentDao appointmentDao = new AppointmentDao();
	private static final Logger LOGGER = Logger.getLogger(AppointmentService.class.getName());
	/**
	 * Retrieves all appointments from the database.
	 * @return List of all appointments, or an empty list if an error occurs
	 */
	public List<Appointment> getAllAppointments(){
		try (Connection dbConnection= DbManager.getInstance().getConnection()){
			return appointmentDao.getAllAppointments(dbConnection);
		}catch(SQLException e){
			LOGGER.log(Level.SEVERE,"Fehler beim Abrufen aller Termine",e);
			return new ArrayList<>();
		}
	}
	/**
	 * Retrieves a single appointment by its ID.
	 * @param id the appointment ID
	 * @return the appointment if found, or null if not found or error occurs
	 */
	public Appointment getAppointmentById( int id ){
		try (Connection dbConnection= DbManager.getInstance().getConnection()){
			return appointmentDao.getAppointmentById(id,dbConnection);
		}catch(SQLException e){
			LOGGER.log(Level.SEVERE,"Fehler beim Abrufen des Termins mit der ID:"+ id,e);
			return null;
		}
	}
	
	/**
	 * Add a new appointment to the database after validating its fields
	 * @param appointment the appointment to add
	 * @return true if the insertion was successful, false otherwise
	 */
	public boolean addAppointment(Appointment appointment){
		if(!isValid(appointment)){
			return false;
		}
		try (Connection dbConnection= DbManager.getInstance().getConnection()){
			return appointmentDao.insertAppointment(dbConnection,appointment);
		}catch(SQLException e){
			LOGGER.log(Level.SEVERE,"Fehler beim Hinzufügen eines neuen Termins",e);
			return false;
		}
	}
	/**
	 * Updates an existing appointment in the database after validating it.
	 * @param appointment the appointment to update
	 * @return true if the update was successful, false otherwise
	 */
	public boolean updateAppointment(Appointment appointment){
		if(!isValid(appointment)){
			return false;
		}
		try (Connection dbConnection= DbManager.getInstance().getConnection()){
			return appointmentDao.updateAppointment(dbConnection,appointment);
		}catch(SQLException e){
			LOGGER.log(Level.SEVERE,"Fehler beim Aktualisieren des Termins mit der ID: "+ appointment.getId(),e);
			return false;
		}
	}
	/**
	 * Deletes an appointment by its ID.
	 * @param id the ID of the appointment to delete
	 * @return true if deletion was successful, false otherwise
	 */
	public boolean deleteAppointment(int id){
		try (Connection dbConnection= DbManager.getInstance().getConnection()){
			return appointmentDao.deleteAppointment(dbConnection,id);
		}catch (SQLException e){
			LOGGER.log(Level.SEVERE,"Fehler beim Löschen des Termins mit der ID: "+ id,e);
			return false;
		}
	}
	
	private boolean isValid(Appointment appointment){
		return appointment != null &&
				appointment.getDate() != null &&
				appointment.getDoctorId()>0 &&
				appointment.getPatientId()>0 &&
				appointment.getNote()!=null &&
				appointment.getStatus()!=null;
	}
	
}
