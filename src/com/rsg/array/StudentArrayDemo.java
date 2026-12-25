package com.rsg.array;

public class StudentArrayDemo {

	public static void main(String[] args) {
		
		Student[] student = new Student[5];
		
		student[0] = new Student(101, "Poonam");
		
		student[1] = new Student(102, "Santosh");
		
		System.out.println(student[0]);

	}

}
