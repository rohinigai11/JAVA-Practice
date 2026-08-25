package com.qsp;

public class SumArray {

	public static void main(String[] args) {
		
		int[] arr= {10,20,30,40};
		
		int sum = 0;
		int count =0;
		for(int i=0; i<arr.length; i++)
		{
			sum+=arr[i];
			count++;
		}
		
		System.out.println("Sum: "+sum);
		System.out.println("No. of elements: "+count);
		System.out.println("Average: "+(sum/count));
	}
}
