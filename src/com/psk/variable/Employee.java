package com.psk.variable;

public class Employee {

	int empId;
	String empName;
	double salary;
	
	public static void main(String[] args) {
		
		Employee emp = new Employee();
		
		emp.empId = 103;
		emp.empName = "Pooja";
		emp.salary = 10.3824;
		
		System.out.println(emp.empId);
		System.out.println(emp.empName);
		System.out.println(emp.salary);
	}
}
