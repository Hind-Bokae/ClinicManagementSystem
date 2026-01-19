package de.hbokae.hbjfxclinicapp.logic.database;

import de.hbokae.hbjfxclinicapp.model.Doctor;
import de.hbokae.hbjfxclinicapp.model.enums.Specialization;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 * Data Access Object (DAO) class for managing doctors in the database.
 * Provides CRUD operations using JDBC.
 */
public class DoctorDao {
	/**
	 * Retrieves all doctors from the database.
	 * @param dbConnection the active database connection
	 * @return a list of all doctors
	 * @throws SQLException if a database error occurs
	 */
	public List<Doctor> getAllDoctors(Connection dbConnection) throws SQLException {
		List<Doctor> doctors = new ArrayList<>();
		String selectQuery = "SELECT id ,doctor_name,specialization FROM doctors";
		
		try (PreparedStatement selectDoctorStmt = dbConnection.prepareStatement(selectQuery) ) {
			ResultSet resultTable = selectDoctorStmt.executeQuery();
			while(resultTable.next()) {
				int id= resultTable.getInt("id");
				String         name           = resultTable.getString("doctor_name");
				Specialization specialization = Specialization.valueOf(resultTable.getString("specialization").toUpperCase());
				doctors.add(new Doctor(id,name,specialization));
			}
		}
		return doctors;
	}
	
	/**
	 * Retrieves an doctor by its ID.
	 * @param id the doctor ID
	 * @param dbConnection the active database connection
	 * @return the doctor if found, or null otherwise
	 * @throws SQLException if a database error occurs
	 */
	public Doctor getDoctorById(int id, Connection dbConnection) throws SQLException {
		Doctor doctor = null;
		String selectByIdQuery = "SELECT id ,doctor_name,specialization FROM doctors WHERE id = ?";
		
		try (PreparedStatement selectByIdDoctorStmt = dbConnection.prepareStatement(selectByIdQuery) ) {
			selectByIdDoctorStmt.setInt(1, id);
			try (ResultSet resultTable = selectByIdDoctorStmt.executeQuery()) {
				if(resultTable.next()) {
					String name = resultTable.getString("doctor_name");
					Specialization specialization = Specialization.valueOf(
							resultTable.getString("specialization").toUpperCase());
					doctor = new Doctor(id,name,specialization);
				}
			}
		}
		return doctor;
	}
	
	/**
	 * Inserts a new doctor into the database.
	 * @param dbConnection the active database connection
	 * @param doctor the doctor to insert
	 * @return true if the operation successful, false otherwise
	 * @throws SQLException if a database error occurs
	 */
	public boolean insertDoctor(Connection dbConnection, Doctor doctor) throws SQLException {
		String insertQuery = "INSERT INTO doctors (doctor_name,specialization) VALUES (?,?)";
		
		try (PreparedStatement insertDoctorStmt = dbConnection.prepareStatement(insertQuery, Statement.RETURN_GENERATED_KEYS) ) {
			insertDoctorStmt.setString(1, doctor.getName());
			insertDoctorStmt.setString(2, doctor.getSpecialization().toString());
			int numOfAffectRows=insertDoctorStmt.executeUpdate();
			if(numOfAffectRows>0) {
				try (ResultSet resultTable = insertDoctorStmt.getGeneratedKeys()) {
					if(resultTable.next()) {
						doctor.setId(resultTable.getInt(1));
					}
					return true;
				}
			}
		}
		return false;
	}
	
	/**
	 * Updates an existing doctor in the database.
	 * @param dbConnection the active database connection
	 * @param doctor the doctor to update
	 * @return true if successful, false otherwise
	 * @throws SQLException if a database error occurs
	 */
	public boolean updateDoctor(Connection dbConnection, Doctor doctor) throws SQLException {
		String updateQuery= "UPDATE doctors SET doctor_name=?, specialization=? WHERE id=?";
		
		try (PreparedStatement updateDoctorStmt = dbConnection.prepareStatement(updateQuery) ) {
			updateDoctorStmt.setString(1, doctor.getName());
			updateDoctorStmt.setString(2, doctor.getSpecialization().toString());
			updateDoctorStmt.setInt(3, doctor.getId());
			int numOfAffectRows=updateDoctorStmt.executeUpdate();
			return numOfAffectRows>0;
		}
	}
	
	/**
	 * Deletes an doctor from the database by its ID.
	 * @param dbConnection the active database connection
	 * @param id the ID of the doctor to delete
	 * @return true if successful, false otherwise
	 * @throws SQLException if a database error occurs
	 */
	public boolean deleteDoctor(Connection dbConnection, int id) throws SQLException {
		String deleteQuery = "DELETE FROM doctors WHERE id=?";
		
		try (PreparedStatement deleteDoctorStmt = dbConnection.prepareStatement(deleteQuery) ) {
			deleteDoctorStmt.setInt(1, id);
			int numOfAffectRows=deleteDoctorStmt.executeUpdate();
			return numOfAffectRows>0;
		}
	}
}
