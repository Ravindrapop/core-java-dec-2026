package com.psk.array;

public class ArrayAverage {
	
	  public static void main(String[] args) {

	        int[] arr = {10, 20, 30, 40, 50};

	        int sum = arr[0] + arr[1] + arr[2]
	                + arr[3] + arr[4];

	        int average = sum / arr.length;

	        System.out.println("Average = " + average);
	    }

}
