package de.hbokae.hbjfxclinicapp.testStuff;

import de.hbokae.hbjfxclinicapp.data.DataFactory;
import de.hbokae.hbjfxclinicapp.logic.database.DbManager;
import de.hbokae.hbjfxclinicapp.logic.database.DoctorDao;
import de.hbokae.hbjfxclinicapp.logic.service.DoctorService;

public class TestStuff {
	public static void main(String[] args){
		boolean isDatabaseOnline = DbManager.getInstance().isDatabaseOnline();
		if(isDatabaseOnline){
			System.out.println("Connected to database.");
			
		}else {
			System.out.println("Not connected to database.");
		}
		
		
		
	
	
//	UserDao userDao = new UserDao();
//	String username = "admin";
//	String passwordHash = "1234";
//	boolean checkPassandUsername =userDao.checkLogin(username, passwordHash);
//	if(checkPassandUsername){
//		System.out.println("Login erfolgreich");
//
//	}else{
//		System.out.println("Konnte nicht erfolgreich");
//	}
	}
}
