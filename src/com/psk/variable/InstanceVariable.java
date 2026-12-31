package com.psk.variable;

public class InstanceVariable {
	
		
		int id;
		String name;
		
		 public InstanceVariable(int id , String name) {
		 
		 this.id=id;
		 this.name=name;
		 
	}
	
	public static void main(String[] args) {
		
	 InstanceVariable iv = new InstanceVariable(101, "Poonam");
	 
	 System.out.println(iv.id);
	 System.out.println(iv.name);
	}


}