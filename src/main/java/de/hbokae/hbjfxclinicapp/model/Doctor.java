package de.hbokae.hbjfxclinicapp.model;


import de.hbokae.hbjfxclinicapp.model.enums.Specialization;

import java.util.ArrayList;
import java.util.List;

public class Doctor extends BaseModel{
	//region 0. Konstanten
	
	//endregion
	
	//region 1. Attribute
	private Specialization specialization;
	// todete
	private static List<Doctor> allDoctors = new ArrayList<>();
	//endregion
	
	//region 2. Konstruktoren
	public Doctor(){
		super();
		this.specialization = Specialization.GENERAL;
	}
	
	public Doctor(Specialization specialization){
		this();
		this.specialization = specialization;
	}
	public Doctor(String name, Specialization specialization){
		this();
		this.setName(name);
		this.specialization = specialization;
	}
	
	public Doctor(int id, String name, Specialization specialization){
		super(id, name);
		this.specialization = specialization;
		allDoctors.add(this);
	}
	
	
	
	
	//endregion
	
	//region 3. Getter und Setter
	public Specialization getSpecialization() {
		return specialization;
	}
	public void setSpecialization(Specialization specialization) {
		this.specialization = specialization;
	}
	
	public static List<Doctor> getAllDoctors(){
		return allDoctors;
	}
	public static Doctor getAllDoctorById(int id) {
		for(Doctor doctor : getAllDoctors()){
			if(doctor.getId() == id){
				return doctor;
			}
		}
		return null;
	}
	//endregion
	
	//region 4. toString
	
	@Override
	public String toString() {
		return getName();
		//return "Doctor {"+ super.toString() +
		//		"specialization=" + specialization + "}";
	}
	
	//endregion
	//region 5 lokalisierten Text der Spezialisierung und andere Methoden
	public  String getSpezialisationText(){
		return specialization.getLocalizedText();
	}
	
	public static void refreshDoctor(List<Doctor> newDoctors) {
		allDoctors.clear();
		allDoctors.addAll(newDoctors);
	}
	//endregion
}
