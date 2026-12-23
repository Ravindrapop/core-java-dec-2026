package com.psk.variable;


public class Test1 {

    int a = 100;
     //a is an instance variable. Every object has a separate copy.
    
    static int b = 200;
//b is a static variable. Both objects share the same copy.
    
    public static void main(String[] args) {

        Test1 t1 = new Test1();
        Test1 t2 = new Test1();

        t1.a = 500;
        t1.b = 600;

        t2.a = 700;
        t2.b = 800;

        System.out.println(t1.a + " " + t1.b);
        System.out.println(t2.a + " " + t2.b);
    }
}


