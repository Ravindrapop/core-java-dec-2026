package com.nsg.array;

public class ArrayDemo {

	 
	public static void main(String[] args) {
			
			int[] a = {10,20,30,40,50};
			
			System.out.println(a[4]);
			
			char[] ch = {'a','e','i','o','u'};
			
			System.out.println(ch[3]);
			
			String[] str = {"Shailendra","Nikhil","Dev"};
			
			System.out.println(str[2]);
			
			
			System.out.println("Array a's length: "+a.length);
			
			String name = "Nikhil";
			
			System.out.println(name.length());
			
			System.out.println("Iterate int array using for loop: ");
			
			for(int i=0; i<a.length; i++) {
				System.out.println(a[i]);
			}
			
			

		}

	}

