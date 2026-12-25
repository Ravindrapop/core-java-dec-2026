package com.sg.array;

public class EmployeeArrayDemo {

	public static void main(String[] args) {

		Employee employee[] = new Employee[5];
		employee[0] = new Employee(101, "Shailendra Gurjar");
		employee[1] = new Employee(102, "Shukhvendra Gurjar");
		employee[2] = new Employee(103, "Devendra Gurjar");
		employee[3] = new Employee(104, "Nikhil Gurjar");
		employee[4] = new Employee(105, "Ramendra Gurjar");
		
		
		System.out.println(employee[0]);
		System.out.println(employee[1]);
		System.out.println(employee[2]);
		System.out.println(employee[3]);
		System.out.println(employee[4]);
		

	}

}
