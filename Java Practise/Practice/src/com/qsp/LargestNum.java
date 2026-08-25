package com.qsp;

public class LargestNum {
	
	public static void Max(int[] arr)
	{
		int max=arr[0];
		for(int i=1; i<arr.length; i++)
		{
			if(arr[i]>max)
			{
				max=arr[i];
			}
		}
		System.out.println(max); 
	}
	
	public static void main(String[] args) {
		
		int[] arr= {-10,-20,-30,-40,-50};
		
//		int res = Max(arr);
//		System.out.println(res);
		
		int max=arr[0];
		for(int i=1; i<arr.length; i++)
		{
			if(arr[i]>max)
			{
				max=arr[i];
			}
		}
		System.out.println(max);
		
	}
}
