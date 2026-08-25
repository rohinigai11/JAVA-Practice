package com.qsp;

public class RemoveDuplicate {

	public static void main(String[] args) {
		
		int[] arr = {1,2,3,2,4,1,1,5,5};
//		int count=0;
//		for(int i=0; i<arr.length; i++)
//		{
//			boolean isDuplicate= false;
//			for(int j=0; j<i; j++)
//			{
//				if(arr[i] == arr[j])
//				{
//					isDuplicate=true;
//					count++;
//					break;
//				}
//			}
//			
//			if(!isDuplicate)
//			{
//				System.out.print(arr[i]+" ");
//			}
//		}
//		
//		System.out.println("\n----");
//		System.out.println(count);
//		
		
		for(int i=0; i<arr.length; i++)
		{
			boolean isDuplicate = false;
			
			for(int j=0; j<i; j++)
			{
 				if(arr[i] == arr[j])
 				{
 					isDuplicate=true;
 					break;
 				}
			}
			
			if(!isDuplicate)
			{
				System.out.print(arr[i]+" ");
			}
		}
		
	}
}
