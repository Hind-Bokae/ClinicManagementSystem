package de.hbokae.hbjfxclinicapp.model.enums;

public enum AppointmentStatus {
	SCHEDULED("SCHEDULED"),
	COMPLETED("COMPLETED"),
	CANCELED("CANCELED"),;
	
	private final String localizedText ;
	AppointmentStatus(String localizedText) { this.localizedText = localizedText; }
	public String getLocalizedText() { return localizedText; }
	
	public static AppointmentStatus fromString(String localizedText)
	{
		for (AppointmentStatus appointment : AppointmentStatus.values()) {
			if (appointment.getLocalizedText().equals(localizedText)) {
				return appointment;
			}
		}
		return SCHEDULED;
	}
	
}
