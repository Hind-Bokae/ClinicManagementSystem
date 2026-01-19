package de.hbokae.hbjfxclinicapp.model;

import de.hbokae.hbjfxclinicapp.model.enums.Gender;


import java.util.ArrayList;
import java.util.List;

public class Patient extends BaseModel{
	//region 0. Konstanten
	
	//endregion
	//region 1. Attribute
	private String phoneNumber;
	private Gender gender;
	private int age;
	private static List<Patient> allPatients = new ArrayList<>();
	//endregion
	
	//region 2. Konstruktoren
	public Patient() {
		this.gender= Gender.MALE;
		this.phoneNumber="";
		this.age=0;
	}
	
	public Patient(String name,  int age,Gender gender, String phoneNumber) {
		this();
		this.setName(name);
		this.age=age;
		this.gender = gender;
		this.phoneNumber = phoneNumber;
		
	}
	
	public Patient(int id, String name, int age, Gender gender, String phoneNumber) {
		this();
		this.setId(id);
		this.setName(name);
		this.age=age;
		this.gender = gender;
		this.phoneNumber=phoneNumber;
	}
	
	
	
	//endregion
	//region 3. Getter und Setter
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public Gender getGender() {
		return gender;
	}
	public void setGender(Gender gender) {
		this.gender = gender;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	public static List<Patient> getAllPatients() {
		return allPatients;

	}
	public static Patient getAllPatientById(int id) {
		for(Patient patient:getAllPatients()){
			if(patient.getId()==id){
				return patient;
			}
		}
		return null;
	}
	//endregion
	//region 4. toString
	@Override
	public String toString() {
		return getName();
//		return "Patient{"+
//				super.toString()+
//				"age="+this.age+"phoneNumber=" + this.phoneNumber + ", gender=" + this.gender + '}';
	}
	//endregion
	//region andere Methoden
	public static void refreshPatient(List<Patient> newPatients) {
		allPatients.clear();
		allPatients.addAll(newPatients);
	}
	//endregion
}
