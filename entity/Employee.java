package com.codegnan.javaapp18022026.entity;

public class Employee implements Comparable {
	private int id;
	private String firstName;
	private String lastName;
	public Employee() {
		
	}
	public Employee(int id, String firstName, String lastName) {
		
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
	}
	public int getId() {
		return id;
	}
	public String getFirstName() {
		return firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setId(int id) {
		this.id = id;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	@Override
	public int compareTo(Object o) {
		Employee currentEmp=this;
		Employee otherEmp=(Employee)o;
		if(currentEmp.id>otherEmp.id) {
			return 1;
		}
		else if(currentEmp.id<otherEmp.id) {
			return -1;
		}
		return 0;
	}
	

}
