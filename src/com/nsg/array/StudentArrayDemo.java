package com.nsg.array;

import com.rsg.array.Student;

public class StudentArrayDemo {

	public static void main(String[] args) {
		
		Student[] student = new Student[5];
		
		student[0] = new Student(101, "Nikhil");
		
		student[1] = new Student(102, "Dev");
		
		System.out.println(student[0]);

	}

}
