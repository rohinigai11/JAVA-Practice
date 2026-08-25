package com.qsp;

public class SmallestNum {
	
	
	public static int Small(int[] arr)
	{
		int min=arr[0];
		
		for(int i=0; i<arr.length;i++)
		{
			if(min>arr[i])
			{
				min=arr[i];
			}
		}
		return min;
	}
	public static void main(String[] args) {
		
		int[] arr = {10,20,30,40,50};
		int res = Small(arr);
		System.out.println(res);
		
	}

}
