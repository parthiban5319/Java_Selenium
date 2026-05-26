package org.oops;

public class EmployeeChildConstructorDetails extends EmployeeParentConstructorClass{
	
	public EmployeeChildConstructorDetails() {
		System.out.println("I am a Child non parameterized constructor");
	}
	
	public EmployeeChildConstructorDetails(int idNo) {
		super(12);
		System.out.println(idNo);
	}
	
	public EmployeeChildConstructorDetails(String email) {
		System.out.println(email);
	}
		

	public static void main(String[] args) {
		EmployeeChildConstructorDetails e = new EmployeeChildConstructorDetails(2223);
		
	}

}
