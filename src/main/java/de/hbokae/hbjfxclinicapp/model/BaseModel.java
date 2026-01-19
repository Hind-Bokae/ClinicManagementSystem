package de.hbokae.hbjfxclinicapp.model;

public abstract class BaseModel {
	//region 0. Konstanten
	protected static final int    DEFAULT_ID  = -1;
	protected static final String NO_NAME_YET = ">noNameYet<";
	//endregion
	
	//region 1. Attribute
	private int    id;
	private String name;
	//endregion
	
	//region 2. Konstruktoren
	public BaseModel() {
		this.setId(DEFAULT_ID);
		this.setName(NO_NAME_YET);
	}
	
	public BaseModel(int id, String name) {
		this();
		this.setId(id);
		this.setName(name);
	}
	
	//endregion
	
	//region 3. Getter und Setter
	
	public Integer getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		if(name != null && !name.isBlank()){
			this.name = name;
		}
	}
	
	//endregion
	
	//region 4. toString
	
	@Override
	public String toString() {
		return id+"-"+name;
		
	}
	
	//endregion
	
}
