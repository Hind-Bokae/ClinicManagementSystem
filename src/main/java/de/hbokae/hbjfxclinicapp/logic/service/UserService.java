package de.hbokae.hbjfxclinicapp.logic.service;


import de.hbokae.hbjfxclinicapp.logic.database.DbManager;
import de.hbokae.hbjfxclinicapp.logic.database.UserDao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Service class for managing user authentication.
 * Delegates login verification to the UserDao.
 */
public class UserService {
	private UserDao userDao = new UserDao();
	private static final Logger LOGGER = Logger.getLogger(UserService.class.getName());
	
	/**
	 * Attempts to log in a user with the given credentials.
	 *
	 * @param username the username
	 * @param password the plain-text password
	 * @return true if the credentials are valid, false otherwise
	 */
	public boolean authenticateUser(String username, String password) {
		if(username==null || password==null){
			return false;
		}
		try (Connection dbConnection = DbManager.getInstance().getConnection()) {
			return userDao.checkLogin(username, password, dbConnection);
		} catch (SQLException e) {
			LOGGER.log(Level.SEVERE,"Fehler beim Login-Versuch",e);
			return false;
		}
	}
}
