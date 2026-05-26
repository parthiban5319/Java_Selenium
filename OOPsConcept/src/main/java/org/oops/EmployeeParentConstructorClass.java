package org.oops;

public class EmployeeParentConstructorClass {
	
	//default constructor
	public EmployeeParentConstructorClass() {
		System.out.println("Im a constructor");
	}
	
	//parameterized constructor
	public EmployeeParentConstructorClass(int age){
			System.out.println(age);
	}
	
	//parameterized constructor
	public EmployeeParentConstructorClass(String name){
		System.out.println(name);
	}
	
	//parameterized constructor
	public EmployeeParentConstructorClass(long phoneNum, float salary) {
		System.out.println(phoneNum +"\n"+ salary);
	}

	

}
