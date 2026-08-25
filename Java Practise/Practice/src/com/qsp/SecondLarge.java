package com.qsp;

public class SecondLarge {

	public static void main(String[] args) {
		
		int[] arr = {10,20,30,40,50};
		
		int firstMax=Integer.MIN_VALUE;
		int secondMax = firstMax;
		
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]>firstMax)
			{
				firstMax= arr[i];
			}
		}
		
		for(int i=0; i<arr.length;i++)
		{
			if(arr[i]<firstMax && arr[i]>secondMax)
			{
				secondMax=arr[i];
			}
		}
		
		System.out.println(firstMax+"\n"+secondMax);
		
	}
}
