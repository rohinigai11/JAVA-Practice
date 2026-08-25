package com.qsp;

import java.util.Arrays;

public class NthSmallest {

	public static void main(String[] args) {
		
		
		int[] arr = {10,20,40,50};
		
		int n =2;
		
		for(int j=0; j<n; j++)
		{
			int min =0; 
			for(int i=0; i<arr.length; i++)
			{
				if(arr[i]<arr[min])
				{
					min = i;
				}
			}
			
			if(j==n-1)
			{
				System.out.println(arr[min]);
			}
			
			arr[min] = Integer.MAX_VALUE;
		}
		
//		Arrays.sort(arr);
//		int nth = arr[arr.length-n];
//		System.out.println(nth);
	}
}
