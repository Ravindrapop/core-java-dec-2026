package com.rg.array;

public class StudentArray {

	public static void main(String[] args) {
		
		Student[] student = new Student [5];
		
		student [0] = new Student (101, "Ramendra");
		
		student [1] = new Student (102, "Abhendra");
		
		System.out.println(student[0]);

		System.out.println(student[1]);
	}

}
