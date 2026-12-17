package com.aa.variables;

public class InstanceVariableDemo {
	
	 int id;
	 String name;
	 
	 public InstanceVariableDemo(int id , String name) {
		 this.id=id;
		 this.name=name;
	 }

			 public static void main(String[] args) {
				 InstanceVariableDemo ivd = new InstanceVariableDemo(101, "Aditya Ahamana");
				
				System.out.println(ivd.id);
				
				System.out.println(ivd.name);

		
	}

}
