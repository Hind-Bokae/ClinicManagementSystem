package de.hbokae.hbjfxclinicapp.model;

public class User extends BaseModel {
	//region 0. Konstanten
	
	//endregion
	//region 1. Attribute
	private String username;
	private String passwordHash;
	//endregion
	//region 2. Konstruktoren
	public User(){
		this.username = NO_NAME_YET;
		this.passwordHash = null;
		
	}
	
	public User(int id,String name) {
		this();
		this.setId(id);
		this.setName(name);
		
		
	}
	public User(int id , String name,String username, String passwordHash){
		this(id,name);
		this.setUsername(username);
		this.setPasswordHash(passwordHash);
		
	}
	//endregion
	
	//region 3. Getter und Setter
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPasswordHash() {
		return passwordHash;
	}
	public void setPasswordHash(String passwordHash) {
		if (passwordHash != null && !passwordHash.isBlank()) {
			this.passwordHash = passwordHash;
		}
	}
	//endregion
	
	//region 4. toString
	@Override
	public String toString()
	{
		return "User {"
		+super.toString()+
				"username=" + username + ", passwordHash=**** }";
		
	}
	//endregion
	
}
