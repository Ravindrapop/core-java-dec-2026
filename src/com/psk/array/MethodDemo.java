package com.psk.array;

public class MethodDemo {
	
	public static void myCollegeName(String name) {
		
		System.out.println("I am a first-year student at "+name);
	}
	
	public static void main(String[] args) {

		String[] a = {"Maharana Pratap College of Technology"};
		
		myCollegeName(a[0]);
	}

}
