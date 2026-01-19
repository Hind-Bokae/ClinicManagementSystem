package de.hbokae.hbjfxclinicapp.model.enums;

public enum Gender {
	MALE("Male"),
	FEMALE("Female"),;
	
	private final String localizedType;
	Gender (String localizedType) {
		this.localizedType = localizedType;
	}
	
	public String getLocalizedType() {
		return localizedType;
	}
	
	
	public static Gender fromString(String localizedText)
	{
		for (Gender g : Gender.values())
			{
			if (g.toString().equals(localizedText))
			{
				return g;
			}
			}
		return MALE;
	}
	
}
