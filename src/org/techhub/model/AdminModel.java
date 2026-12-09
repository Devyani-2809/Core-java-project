package org.techhub.model;

public class AdminModel extends UserModel {
	private int sal;

	public AdminModel()
	{
		
	}
	public AdminModel(String email, String contact) {
		super(1, "ADMIN", email, contact);
	}

	public int getSal() {
		return sal;
	}

	public void setSal(int sal) {
		this.sal = sal;
	}

	public String getAggDoc() {
		return aggDoc;
	}

	public void setAggDoc(String aggDoc) {
		this.aggDoc = aggDoc;
	}

	private String aggDoc;
}
