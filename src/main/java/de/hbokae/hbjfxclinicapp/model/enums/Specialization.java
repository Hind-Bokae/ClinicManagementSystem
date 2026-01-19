package de.hbokae.hbjfxclinicapp.model.enums;

public enum Specialization {
	GENERAL("General"),
	PEDIATRICS("Pediatrics"),
	DENTAL("Dental"),;
	
	private final String localizedText ;
	Specialization(String localizedText) { this.localizedText = localizedText; }
	public String getLocalizedText() { return localizedText; }
	
	public static Specialization fromString(String localizedText) {
		for (Specialization specialization : Specialization.values()) {
			if (specialization.name().equalsIgnoreCase(localizedText)) {
				return specialization;
			}
		}
		return GENERAL;
	}
}
