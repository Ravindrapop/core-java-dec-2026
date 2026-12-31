package com.skg.array;

public class ArrayDemo {
	public static void main(String[] args) {
		
		int[] a = {1,2,3,4,5};
		
		System.out.println(a[4]);
		
		char[] ch = {'a','e','i','o','u'};
		
		System.out.println(ch[3]);
		
		String[] str = {"Abhishek","Nikhil","Shailendra","Devendra","Ramendra"};
		
		System.out.println(str[2]);
		
		
		System.out.println("Array a's length: "+a.length);
		
		String name = "Sukhvendra";
		
		System.out.println(name.length());
		
		System.out.println("Iterate int array using for loop: ");
		
		for(int i=0; i<a.length; i++) {
			System.out.println(a[i]);
		}
		
		

	}


}
