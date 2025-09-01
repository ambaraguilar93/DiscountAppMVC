package com.mycompany.discountappmvc.model.user;

public class User {
	private String rut;
	private String name;

	public User(String rut, String name) {
		this.rut = rut;
		this.name = name;
	}

	public String getRut() {
		return rut;
	}

	public void setRut(String rut) {
		this.rut = rut;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "User [rut=" + rut + ", name=" + name + "]";
	}

}
