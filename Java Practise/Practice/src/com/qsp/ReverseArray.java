package com.qsp;

import java.util.Arrays;

public class ReverseArray {

	public static void main(String[] args) {
		
		int[] arr = {10,20,30,40,50};
		
		
		for(int i=0; i<arr.length; i++)
		{
			int num = arr[i];
			
			int rev = 0;
			
			while(num!=0)
			{
				int rem = num %10;
				rev= rev*10+rem;
				num/=10;
			}
			
			arr[i] = rev;
		}
		
		System.out.println(Arrays.toString(arr));
		
		for(int i=0, j=arr.length-1; i<j; i++,j--)
		{
			int temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
		}
		System.out.println(Arrays.toString(arr));
	}
}
