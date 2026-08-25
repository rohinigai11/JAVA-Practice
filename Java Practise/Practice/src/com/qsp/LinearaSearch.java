package com.qsp;

public class LinearaSearch {

	
	public static void main(String[] args) {
		
		int[] arr = {10,20,30,40};
		
		int key = 3;
		boolean isFound = false;
		
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]==key)
			{
				System.out.println("Element found at index: "+i);
				isFound=true;
				break;
			}
		}
		
		if(!isFound)
		{
			System.out.println("Element not found");
		}
		
	}
}

