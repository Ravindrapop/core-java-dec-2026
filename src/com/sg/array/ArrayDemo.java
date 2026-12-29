package com.sg.array;

public class ArrayDemo {
	public static void main(String[] args) {
		System.out.println("String Array :");

		String str[] = { "Sukhvendra", "Dev", "Shailendra", "Ramendra", "Abhendsra" };

		for (int i = 0; i < str.length; i++) {
			System.out.println(str[i]);
		}

		System.out.println("integer Array :");

		int arr[] = { 10, 20, 30, 40, 50 };

		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);

		}
		System.out.println("Character Array :");

		char ch[] = { 'a', 'e', 'i', 'o', 'u' };
		for (int i = 0; i < ch.length; i++) {
			System.out.println(arr[i]);

		}
		System.out.println("Float Array :");

		float f[] = { 10.0f, 2.5f, 6.0f, 8.9f, 3.9f };

		for (int i = 0; i < f.length; i++) {
			System.out.println(f[i]);
		}
		System.out.println("Double Array :");

		double d[] = { 10.30, 22.55, 6.09, 8.94, 3.49 };

		for (int i = 0; i < d.length; i++) {
			System.out.println(d[i]);
		}
		System.out.println("Long Array :");

		long[] l = { 1234L, 677888L, 988765444L, 3456789567L, 9876543L };

		for (int i = 0; i < l.length; i++) {
			System.out.println(l[i]);
		}

	}

}
