package com.psk.variable;

public class Test {
	
	int x = 10;
	static int y = 20;
	
	
	public static void main (String[] args) {
		 
		Test t = new Test();
		 t.x=888;
		 t.y=999;
		 
		 Test t2 = new Test();
		 
		 System.out.println(t2.x +" "+t2.y);
	}

}
