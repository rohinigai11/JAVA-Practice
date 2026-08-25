package com.qsp;

import java.util.Arrays;

public class LeftArray {

	public static void main(String[] args) {
		int[] arr = {10,20,30,40,50};
		
		System.out.println("Before Left Shift\n "+ Arrays.toString(arr));
		
//		int temp = arr[0];
//		
//		for(int i=0; i<arr.length-1; i++)
//		{
//			arr[i] = arr[i+1];
//		}
//		
//		arr[arr.length-1] = temp;
		
		
		
		int n = 2;
		for(int j=0; j<n; j++)
		{
			int temp = arr[0];
			for(int i=0; i<arr.length-1; i++)
			{
				arr[i] = arr[i+1];
			}
			
			arr[arr.length-1] = temp;
		}
		
		System.out.println("After Left Shift\n "+ Arrays.toString(arr));
	}

}
