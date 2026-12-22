package com.psk.variable;

public class Student1 {

private int id;
private String name;

	
	public Student1(int id , String name) {
		super();
		this.id = id;
		this.name = name;
	}
	 public int getId() {
		 return id;
	 }
	 
	 public String getName() {
	 return name;
	 }
	 
	 public void setName(String name) {
	 this. name = name;
	 }
	 
	 @Override
	 public String toString() {
		 return "Student [id=" + id +", name=" + name + "]";
	 }
}
