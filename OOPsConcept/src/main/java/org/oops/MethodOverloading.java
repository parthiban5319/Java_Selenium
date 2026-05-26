package org.oops;

public class MethodOverloading {

	// same class
	// same method name
	// different arg

	public void employee() {
		System.out.println("Employee Details:");
		System.out.println("=================");
	}

	public void employee(int id) {
		System.out.println("Id :" + id);
	}

	public void employee(String name) {    // based on the datatype differs
		System.out.println("Employee Name is :" + name);  

	}

	public void employee(int id, String name, double salary) { //based on the datatype count
		System.out.println("Employee Id :" + id + " Employee Name is :" + name + " Employee Salary :"+ salary);
	}
	
	public void employee(float salary, long phoneNum) {
		System.out.println("salary :" +salary  + " phoneNum :"+ phoneNum);  
	}
	
	public void employee(long phoneNum, float avgSalary) {  //based on the datatype order
		System.out.println("phoneNum :" + phoneNum  + " avgSalary :"+ avgSalary);  
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MethodOverloading mo = new MethodOverloading();
		mo.employee();
		mo.employee(1);
		mo.employee("Parthiban");
		mo.employee(1000.000f, 6876878776l);
		mo.employee(6876876878l, 343300.49484f);

	}

}
