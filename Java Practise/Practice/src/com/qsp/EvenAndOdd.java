package com.qsp;

public class EvenAndOdd {

	public static void main(String[] args) {
		
		
		int evencount=0;
		int oddcount=0;
		int[] arr = {1,2,3,4,5};
		
		for(int i =0; i<arr.length; i++)
		{
			if(arr[i]%2==0)
			{
				System.out.print(arr[i]+" ");
				evencount++;
			}
		}
		System.out.println("Even Count: "+evencount);
		System.out.println();
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]%2!=0)
			{
				System.out.print(arr[i]+" ");
				oddcount++;
			}
		}
		System.out.println("Odd count: "+oddcount);
	}
}
