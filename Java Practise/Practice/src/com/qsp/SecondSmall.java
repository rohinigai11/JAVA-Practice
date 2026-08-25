package com.qsp;

public class SecondSmall {
	
	public static void main(String[] args) {
		
		int[] arr = {10,20,30,40,50};
		
		int firstMin = Integer.MAX_VALUE;
		int secondMin = firstMin;
		
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]<firstMin)
			{
				firstMin=arr[i];
			}
		}
		
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]>firstMin && arr[i]<secondMin)
			{
				secondMin=arr[i];
			}
		}
		
		System.out.println(firstMin+"\n"+secondMin);
	}

}
