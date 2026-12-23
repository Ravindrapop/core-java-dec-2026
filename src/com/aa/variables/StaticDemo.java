package com.aa.variables;

public class StaticDemo {

	    
	    int x = 10;
	    
	    static int y = 20;


	    public static void main(String[] args) {
	        
	        StaticDemo svd1 = new StaticDemo();
	        
	        svd1.x=200;
	        
	        svd1.y=100;
	        
	        
	        StaticDemo svd2 = new StaticDemo();
	        
	        System.out.println(svd2.x+"  "+svd2.y);


	    }


	}

