package de.hbokae.hbjfxclinicapp.logic.database;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 * Data Access Object (DAO) class responsible for user-related database operations,
 * particularly user login verification.
 */
public class UserDao {
	private static final Logger logger = Logger.getLogger(UserDao.class.getName());
	
	/**
	 * Verifies the login credentials of a user.
	 *
	 * @param username The username provided by the user
	 * @param passwordText The plain-text password input by the user
	 * @param dbConnection An active database connection
	 * @return true if the username exists and the password matches the stored hash; false otherwise
	 */
	public boolean checkLogin(String username, String passwordText, Connection dbConnection) {
		String selectQuery = "SELECT * FROM users WHERE user_name = ? ";
		
		try  (PreparedStatement loginStmt=dbConnection.prepareStatement(selectQuery)){
			loginStmt.setString(1,username);
			try (ResultSet resultTable=loginStmt.executeQuery()){
				if(resultTable.next()){
					String passwordStoreAsHash =resultTable.getString("password_hash");
					String passwordInput =hashPassword(passwordText);
					return passwordStoreAsHash.equals(passwordInput);
				}
			}
		}catch(SQLException ex){
			logger.log(Level.SEVERE,"Fehler bei der Login-Abfrage für Benutzer: "+ username,ex);
		}
		return false;
	}
	/**
	 * Hashes a plain-text password using SHA-256 and returns the resulting hash as a hexadecimal string.
	 *
	 * @param password The plain-text password to hash
	 * @return The hashed password as a hexadecimal string
	 */
	private String hashPassword(String password) {
		try {
			MessageDigest hashMsgDigest = MessageDigest.getInstance("SHA-256");
			byte[] hashBytes = hashMsgDigest.digest(password.getBytes(StandardCharsets.UTF_8));
			StringBuilder hexString = new StringBuilder();
			for (byte hashByte : hashBytes) {
				hexString.append(String.format("%02x", hashByte));
			}
			return hexString.toString();
		} catch (Exception e) {
			throw new RuntimeException("Fehler beim Hashing des Password",e);
		}
	}
}
