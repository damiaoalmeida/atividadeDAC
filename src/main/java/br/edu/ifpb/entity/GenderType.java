package br.edu.ifpb.entity;

public enum GenderType {
	MALE("Male"), 
	FEMALE("Female"), 
	OTHER("Other"), 
	NOT_SPECIFY("Not Specify");
	
	private final String displayName;
	
	GenderType(String displayName){
		this.displayName = displayName;
	}
	
	public String getDisplayName() {
		return displayName;
	}
}