package de.hbokae.hbjfxclinicapp.logic.database;

import de.hbokae.hbjfxclinicapp.model.Appointment;
import de.hbokae.hbjfxclinicapp.model.enums.AppointmentStatus;

import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
/**
 * Data Access Object (DAO) class for managing appointments in the database.
 * Provides CRUD operations using JDBC.
 */
public class AppointmentDao {
	/**
	 * Retrieves all appointments from the database.
	 * @param dbConnection the active database connection
	 * @return a list of all appointments
	 * @throws SQLException if a database error occurs
	 */
	public List<Appointment> getAllAppointments(Connection dbConnection) throws SQLException {
		List<Appointment> appointments = new ArrayList<>();
		String selectQuery= "SELECT * FROM appointments";
		
		try(PreparedStatement selectAppointmentStmt=dbConnection.prepareStatement(selectQuery)) {
			ResultSet resultTable = selectAppointmentStmt.executeQuery();
			while(resultTable.next()) {
				int               id        = resultTable.getInt("id");
				int               patientId = resultTable.getInt("patient_id");
				int               doctorId = resultTable.getInt("doctor_id");
				Date              date      = resultTable.getDate("appointment_date");
				String            note = resultTable.getString("notes");
				AppointmentStatus appointmentStatus=AppointmentStatus.valueOf(resultTable.getString("appointment_status").toUpperCase());
				appointments.add(new Appointment(id,date,patientId,doctorId,note,appointmentStatus));
			}
		}
		return appointments;
	}
	
	/**
	 * Retrieves an appointment by its ID.
	 * @param id the appointment ID
	 * @param dbConnection the active database connection
	 * @return the appointment if found, or null otherwise
	 * @throws SQLException if a database error occurs
	 */
	public Appointment getAppointmentById(int id, Connection dbConnection) throws SQLException {
		Appointment appointment = null;
		String selectByIdQuery= "SELECT * FROM appointments WHERE id = ?";
		
		try(PreparedStatement selectAppointmentByIdStmt=dbConnection.prepareStatement(selectByIdQuery)) {
			selectAppointmentByIdStmt.setInt(1, id);
			try(ResultSet resultTable = selectAppointmentByIdStmt.executeQuery()){
				if(resultTable.next()) {
					Date date = resultTable.getDate("appointment_date");
					int patientId = resultTable.getInt("patient_id");
					int doctorId = resultTable.getInt("doctor_id");
					String note = resultTable.getString("notes");
					AppointmentStatus appointmentStatus=AppointmentStatus.valueOf(
							resultTable.getString("appointment_status").toUpperCase());
					appointment = new Appointment(id,date,patientId,doctorId,note,appointmentStatus);
				}
			}
		}
		return appointment;
	}
	
	/**
	 * Inserts a new appointment into the database.
	 * @param dbConnection the active database connection
	 * @param appointment the appointment to insert
	 * @return true if the operation successful, false otherwise
	 * @throws SQLException if a database error occurs
	 */
	public boolean insertAppointment(Connection dbConnection, Appointment appointment) throws SQLException {
		String insertQuery = "INSERT INTO appointments(appointment_date,patient_id,doctor_id,notes,appointment_status) VALUES (?, ?, ?, ?, ?)";
		
		try(PreparedStatement insertAppointmentStmt=dbConnection.prepareStatement(insertQuery, Statement.RETURN_GENERATED_KEYS)) {
			insertAppointmentStmt.setTimestamp(1, new Timestamp(appointment.getDate().getTime()));
			insertAppointmentStmt.setInt(2, appointment.getPatientId());
			insertAppointmentStmt.setInt(3, appointment.getDoctorId());
			insertAppointmentStmt.setString(4, appointment.getNote());
			insertAppointmentStmt.setString(5,appointment.getStatus().toString());
			int numOfAffectRows=insertAppointmentStmt.executeUpdate();
			if(numOfAffectRows>0) {
				try (ResultSet resultTable = insertAppointmentStmt.getGeneratedKeys()) {
					if(resultTable.next()) {
						appointment.setId(resultTable.getInt(1));
					}
					return true;
				}
			}
		}
		return false;
	}
	/**
	 * Updates an existing appointment in the database.
	 * @param dbConnection the active database connection
	 * @param appointment the appointment to update
	 * @return true if successful, false otherwise
	 * @throws SQLException if a database error occurs
	 */
	public boolean updateAppointment(Connection dbConnection, Appointment appointment) throws SQLException {
		String updateQuery="UPDATE appointments SET appointment_date=?,patient_id=?,doctor_id=?,notes=?, appointment_status=? WHERE id=?";
		try(PreparedStatement updateAppointmentStmt=dbConnection.prepareStatement(updateQuery)) {
			updateAppointmentStmt.setTimestamp(1, new Timestamp(appointment.getDate().getTime()));
			updateAppointmentStmt.setInt(2, appointment.getPatientId());
			updateAppointmentStmt.setInt(3, appointment.getDoctorId());
			updateAppointmentStmt.setString(4, appointment.getNote());
			updateAppointmentStmt.setString(5,appointment.getStatus().toString());
			updateAppointmentStmt.setInt(6, appointment.getId());
			int numOfAffectRows=updateAppointmentStmt.executeUpdate();
			return numOfAffectRows>0;
		}
	}
	/**
	 * Deletes an appointment from the database by its ID.
	 * @param dbConnection the active database connection
	 * @param id the ID of the appointment to delete
	 * @return true if successful, false otherwise
	 * @throws SQLException if a database error occurs
	 */
	public boolean deleteAppointment(Connection dbConnection, int id) throws SQLException {
		String deleteQuery= "DELETE FROM appointments WHERE id = ?";
		try(PreparedStatement deleteAppointmentStmt=dbConnection.prepareStatement(deleteQuery)) {
			deleteAppointmentStmt.setInt(1,id);
			int numOfAffectRows =deleteAppointmentStmt.executeUpdate();
			return numOfAffectRows >0;
		}
	}
	
}
