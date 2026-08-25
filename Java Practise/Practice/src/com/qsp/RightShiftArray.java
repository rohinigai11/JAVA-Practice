package com.qsp;

import java.util.Arrays;

public class RightShiftArray {

	
	public static void main(String[] args) {
		
		int[] arr = {10,20,30,40,50};
		System.out.println("Before right shift array\n" + Arrays.toString(arr));
		
//		int temp = arr[arr.length-1];
//		
//		for(int i=arr.length-1; i>0; i--) {
//			arr[i] = arr[i-1];
//		}
//		
//		arr[0] = temp;
		
		int n = 2;
		for(int j=0; j<n; j++)
		{
			int temp = arr[arr.length-1];
			for(int i=arr.length-1; i>0; i--)
			{
				arr[i] = arr[i-1];
			}
			
			arr[0] = temp;
		}
		
		System.out.println("After right shift array\n "+Arrays.toString(arr));
	}
}
