package com.psk.variable;

public class Student1client {
 
	public static void main(String[] arg) {
		
		Student1 s1 = new Student1(101 , "Poonam");
		Student1 s2 = new Student1(102 , "Kajal");
		
		System.out.println(s1.getId()+" "+ s1.getName());
		
		System.out.println(s2.getName());
		
		
		
	}
	
}
