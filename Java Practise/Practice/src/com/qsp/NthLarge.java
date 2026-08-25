package com.qsp;

import java.util.Arrays;

public class NthLarge {

	public static void main(String[] args) {

		int[] arr = { 10, 20, 30, 40, 50 };
		int n = 3;
		
		
		for(int j=0; j<n; j++)
		{
			int max = 0;
			for(int i=0; i<arr.length; i++)
			{
				if(arr[i]>arr[max])
				{
					max = i;
				}
			}
			
			if(j==n-1)
			{
				System.out.println(arr[max]);
			}
			
			arr[max] = Integer.MIN_VALUE;
		}
		
//		Arrays.sort(arr);
//		int nth = arr[arr.length-n];
//		System.out.println(nth);
//		
	}

}
