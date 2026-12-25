package com.ssg.array;

public class EmployeeClient {

	public static void main(String[] args) {

		Employee[] employee = new Employee[5];

		employee[0] = new Employee(101, "Santosh");
		employee[1] = new Employee(102, "Salendra");
		employee[2] = new Employee(103, "Dev");
		employee[3] = new Employee(104, "Ravindra");
		employee[4] = new Employee(105, "Nikhil");

		System.out.println(employee[0]);
		System.out.println(employee[1]);
		System.out.println(employee[2]);
		System.out.println(employee[3]);
		System.out.println(employee[4]);

	}

}
