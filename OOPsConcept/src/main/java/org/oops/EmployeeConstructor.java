package org.oops;

public class EmployeeConstructor {
	
	//default constructor
	public EmployeeConstructor() {
		this(50);
		System.out.println("Im a constructor");
	}
	
	//parameterized constructor
	public EmployeeConstructor(int age){
			this("parthiban");
			System.out.println(age);
	}
	
	//parameterized constructor
	public EmployeeConstructor(String name){
		this(3668478487l , 55565.00958f);
		System.out.println(name);
	}
	
	//parameterized constructor
	public EmployeeConstructor(long phoneNum, float salary) {
		System.out.println(phoneNum +"\n"+ salary);
	}

	
	public static void main(String[] args) {
		
		EmployeeConstructor e = new EmployeeConstructor();
				
	}

}
