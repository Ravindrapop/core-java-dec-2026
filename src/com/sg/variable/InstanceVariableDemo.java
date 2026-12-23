package com.sg.variable;

public class InstanceVariableDemo {

	int id;
	String name;
	String address;

	public InstanceVariableDemo(int id, String name, String address) {
		this.id = id;
		this.name = name;
		this.address = address;

	}

	@Override
	public String toString() {
		return "InstanceVariableDemo [id=" + id + ", name=" + name + ", address=" + address + "]";
	}

	public static void main(String[] args) {

		InstanceVariableDemo instanceVariableDemo1 = new InstanceVariableDemo(101, "Shailendra Gurjar", "Gwalior MP");
		InstanceVariableDemo instanceVariableDemo2 = new InstanceVariableDemo(102, "Nikhil Gurjar", "Gwalior MP");

		System.out.println(instanceVariableDemo1);
		System.out.println(instanceVariableDemo2);

	}

}
