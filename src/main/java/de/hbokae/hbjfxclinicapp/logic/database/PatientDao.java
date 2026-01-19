package de.hbokae.hbjfxclinicapp.logic.database;

import de.hbokae.hbjfxclinicapp.model.Patient;
import de.hbokae.hbjfxclinicapp.model.enums.Gender;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 * Data Access Object (DAO) class for managing patients in the database.
 * Provides CRUD operations using JDBC.
 */
public class PatientDao {
	/**
	 * Retrieves all patients from the database.
	 * @param dbConnection the active database connection
	 * @return a list of all patients
	 * @throws SQLException if a database error occurs
	 */
	public  List<Patient> getAllPatients(Connection dbConnection) throws SQLException {
		List<Patient> patients = new ArrayList<>();
		String selectQuery = "SELECT id ,patient_name,age,gender,phone_number FROM patients";
		
		try (PreparedStatement selectPatientStmt = dbConnection.prepareStatement(selectQuery) ) {
			ResultSet resultTable = selectPatientStmt.executeQuery();
			while(resultTable.next()) {
				int            id             = resultTable.getInt("id");
				String         name           = resultTable.getString("patient_name");
				int            age             = resultTable.getInt("age");
				Gender           gender          = Gender.valueOf(resultTable.getString("gender").toUpperCase());
				String         phoneNumber      = resultTable.getString("phone_number");
				patients.add(new Patient(id,name,age,gender,phoneNumber));
			}
		}
		return patients;
	}
	
	/**
	 * Retrieves an patient by its ID.
	 * @param id the patient ID
	 * @param dbConnection the active database connection
	 * @return the patient if found, or null otherwise
	 * @throws SQLException if a database error occurs
	 */
	public  Patient getPatientById(int id, Connection dbConnection) throws SQLException {
		Patient patient = null;
		String selectByIdQuery = "SELECT id ,patient_name,age,gender,phone_number FROM patients WHERE id = ?";
		
		try (PreparedStatement selectByIdPatientStmt = dbConnection.prepareStatement(selectByIdQuery) ) {
			selectByIdPatientStmt.setInt(1, id);
			try (ResultSet resultTable = selectByIdPatientStmt.executeQuery()) {
				if(resultTable.next()) {
					String name = resultTable.getString("patient_name");
					int age = resultTable.getInt("age");
					Gender gender = Gender.valueOf(resultTable.getString("gender").toUpperCase());
					String phoneNumber = resultTable.getString("phone_number");
					patient = new Patient(id,name,age,gender,phoneNumber);
				}
			}
		}
		return patient;
	}
	
	/**
	 * Inserts a new patient into the database.
	 * @param dbConnection the active database connection
	 * @param patient the patient to insert
	 * @return true if the operation successful, false otherwise
	 * @throws SQLException if a database error occurs
	 */
	public boolean insertPatient(Connection dbConnection, Patient patient) throws SQLException {
		String insertQuery = "INSERT INTO patients (patient_name,age,gender,phone_number) VALUES (?,?,?,?)";
		
		try (PreparedStatement insertPatientStmt = dbConnection.prepareStatement(insertQuery, Statement.RETURN_GENERATED_KEYS) ) {
			insertPatientStmt.setString(1, patient.getName());
			insertPatientStmt.setInt(2, patient.getAge());
			insertPatientStmt.setString(3, patient.getGender().toString());
			insertPatientStmt.setString(4, patient.getPhoneNumber());
			int numOfAffectRows=insertPatientStmt.executeUpdate();
			if(numOfAffectRows>0) {
				try (ResultSet resultTable = insertPatientStmt.getGeneratedKeys()) {
					if(resultTable.next()) {
						patient.setId(resultTable.getInt(1));
					}
					return true;
				}
			}
		}
		return false;
	}
	
	/**
	 * Updates an existing patient in the database.
	 * @param dbConnection the active database connection
	 * @param patient the patient to update
	 * @return true if successful, false otherwise
	 * @throws SQLException if a database error occurs
	 */
	public boolean updatePatient(Connection dbConnection, Patient patient) throws SQLException {
		String updateQuery= "UPDATE patients SET patient_name=?, age=?,gender=?,phone_number=? WHERE id=?";
		
		try (PreparedStatement updatePatientStmt = dbConnection.prepareStatement(updateQuery) ) {
			updatePatientStmt.setString(1, patient.getName());
			updatePatientStmt.setInt(2, patient.getAge());
			updatePatientStmt.setString(3, patient.getGender().toString());
			updatePatientStmt.setString(4, patient.getPhoneNumber());
			updatePatientStmt.setInt(5, patient.getId());
			int numOfAffectRows=updatePatientStmt.executeUpdate();
			return numOfAffectRows>0;
		}
	}
	
	/**
	 * Deletes an patient from the database by its ID.
	 * @param dbConnection the active database connection
	 * @param id the ID of the patient to delete
	 * @return true if successful, false otherwise
	 * @throws SQLException if a database error occurs
	 */
	public boolean deletePatient(Connection dbConnection, int id) throws SQLException {
		String deleteQuery = "DELETE FROM patients WHERE id=?";
		
		try (PreparedStatement deletePatientStmt = dbConnection.prepareStatement(deleteQuery) ) {
			deletePatientStmt.setInt(1, id);
			int numOfAffectRows=deletePatientStmt.executeUpdate();
			return numOfAffectRows>0;
		}
	}
}
