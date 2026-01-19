package de.hbokae.hbjfxclinicapp.logic.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbManager {
	//region 0. Konstanten
	private static final String JDBC_DRIVER = "org.mariadb.jdbc.Driver";
	private static final String LOCAL_DATABASE_SERVER_NAME = "localhost/";
	private static final String LOCAL_DATABASE_SERVER_IP = "127.0.0.1/";
	private static final String DATABASE_NAME            = "Clinic_db";
	
	private static final String LOCAL_DATABASE_CONNECTION_URL =
			"jdbc:mariadb://" + LOCAL_DATABASE_SERVER_NAME + DATABASE_NAME;
	
	private static final String DATABASE_USER_NAME     = "root";
	private static final String DATABASE_USER_PASSWORD = "";
	//endregion
	//region 1.Attribute
	private static DbManager instance;
	//endregion
	//region 2. Konstruktoren
	private DbManager() {
		try {
			Class.forName(JDBC_DRIVER);
		}catch(ClassNotFoundException e) {
			System.err.println("JDBC_DRIVER konnte nicht geladen werden");
			e.printStackTrace();
		}
	}
	//endregion
	
	//region 3. Get Instanze
	public static DbManager getInstance()
	{
		if(instance == null)
			instance = new DbManager();
		return instance;
	}
	//endregion
	//  get neue Connection und testen
	public Connection getConnection() throws SQLException
	{
		return DriverManager.getConnection(LOCAL_DATABASE_CONNECTION_URL, DATABASE_USER_NAME, DATABASE_USER_PASSWORD);
	}
	
	public boolean isDatabaseOnline()
	{
		try(Connection isOnline = getConnection()) {
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	//endregion
	
	

	
}
