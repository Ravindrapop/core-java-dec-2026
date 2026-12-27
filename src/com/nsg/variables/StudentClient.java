package com.nsg.variables;

import com.rsg.variables.Student;

public class StudentClient {
	
public static void main(String[] args) {
		
		Student student1 = new Student(101, "Nikhil");
		
		
		Student student2 = new Student(102, "Shuku");
		
		
		System.out.println(student1.getId()+" "+student1.getName());
		
		System.out.println(student2.getId());
		
		
		Student student3 = new Student();
		
		
		System.out.println(student3.getId()+" "+student3.getName());
		
		
		
		

	}

}
