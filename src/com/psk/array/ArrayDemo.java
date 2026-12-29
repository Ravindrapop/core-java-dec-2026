package com.psk.array;

public class ArrayDemo {

	
	public static void main(String[] args) {
		
		int[] a = {10,20,30,40,50};
		
		System.out.println(a[1]);
		
		char[] ch = {'a','b','c','d','e'};

		System.out.println(ch[2]);
		
		String[] s = {"Poonam","Kajal","Abhishek","Ashish","Ravindra"};
		
		System.out.println(s[2] + " "+s.length);
		
		for(int i=0; i<s.length; i++) {
			System.out.println(i);
		}
		
		
	}
}
