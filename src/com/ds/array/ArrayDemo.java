package com.ds.array;

public class ArrayDemo {
	public static void main(String[] args) {
		System.out.println("String Array");
		String str[] = { "Dev", "Shailendra", "Sukhvendra", "Nikhil", "Abhendra" };
		for (int i = 0; i <= str.length - 1; i++) {
			System.out.println(str[i]);
		}

		System.out.println("int Array");

		int arr[] = { 10, 20, 30, 40, 50 };
		for (int i = 0; i <= arr.length - 1; i++) {
			System.out.println(arr[i]);
		}

		System.out.println("char Array");

		char ch[] = { 'a', 'e', 'i', 'o', 'u' };
		for (int i = 0; i <= ch.length - 1; i++) {
			System.out.println(ch[i]);
		}

	}
}
