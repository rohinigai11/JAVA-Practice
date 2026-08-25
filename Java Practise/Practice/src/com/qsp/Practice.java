package com.qsp;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Practice {

	
	public static void main(String[] args) {
		
////		large num
//		int[] arr = {10,20,30,40,50};
//		int[] temp = arr.clone();
//		int max=0;
//		for(int i =0; i<arr.length; i++)
//		{
//			if(arr[i]>max)
//			{
//				max=arr[i];
//			}
//		}
//		System.out.println("Large Num: "+max);
//		
////		smallest num
//		int min=arr[0]; 
//		for(int i =0; i<arr.length;i++)
//		{
//			if(arr[i]<min)
//			{
//				min=arr[i];
//			}
//		}
//		System.out.println("Smallest Num "+min);
//		
////		second largest 
//		int firstMax = Integer.MIN_VALUE;
//		int secondMax = firstMax;
//		
//		for(int i=0; i<arr.length; i++)
//		{
//			if(arr[i]>firstMax)
//			{
//				firstMax=arr[i];
//			}
//		}
//		
//		for(int i=0; i<arr.length; i++)
//		{
//			if(arr[i]<firstMax && arr[i]>secondMax)
//			{
//				secondMax=arr[i];
//			}
//		}
//		
//		System.out.println("Second Large: "+secondMax);
//		
//		
////		second smallest num
//		int firstMin=Integer.MAX_VALUE;
//		int secondMin = firstMin;
//		
//		for(int i =0; i<arr.length; i++)
//		{
//			if(arr[i]<firstMin)
//			{
//				firstMin=arr[i];
//			}
//		}
//		
//		for(int i=0; i<arr.length; i++)
//		{
//			if(arr[i]>firstMin && arr[i]<secondMin)
//			{
//				secondMin=arr[i];
//			}
//		}
//		
//		System.out.println("Second Small: "+secondMin);
//		
////		nth large
//		int n = 2;
//		
//		for(int j=0; j<n; j++)
//		{
//			int max1=0;
//			
//			for(int i=1; i<arr.length; i++)
//			{
//				if(arr[i]>arr[max1])
//				{
//					max1=i;
//				}
//			}
//			
//			if(j==n-1)
//			{
//				System.out.println("nth large: "+arr[max1]);
//			}
//			
//			arr[max1] = Integer.MIN_VALUE;
//			
//		}
//		
////		nth small
//		int n1 = 2;
//		for(int j=0; j<n1; j++)
//		{
//			int min1 = 0;
//			
//			for(int i=0; i<temp.length; i++)
//			{
//				if(temp[i]<temp[min1])
//				{
//					min1 = i;
//				}
//			}
//			
//			if(j==n1-1)
//			{
//				System.out.println("nth Small: "+temp[min1]);
//			}
//			
//			temp[min1]= Integer.MAX_VALUE;
//		}
//		
		
//		left shift
		int[] arr1 = {10,20,30,40,50};
		
//		int temp1 = arr1[0];
//		
//		for(int i=0; i<arr1.length-1; i++)
//		{
//			arr1[i] = arr1[i+1];
//		}
//		arr1[arr1.length-1]=temp1;
		System.out.println(Arrays.toString(arr1));
		
//		nth left shift
//		int n = 2;
//		for(int j=0; j<n; j++)
//		{
//			int temp1 = arr1[0];
//			
//			for(int i=0; i<arr1.length-1; i++)
//			{
//				arr1[i] = arr1[i+1];
//			}
//			arr1[arr1.length-1]=temp1;
//			
//		}
//		System.out.println(Arrays.toString(arr1));
		
//		right shift
//		int temp = arr1[arr1.length-1];
//		
//		for(int i = arr1.length-1; i>0; i--)
//		{
//			arr1[i] = arr1[i-1];
//		}
//		
//		arr1[0] = temp;
//		System.out.println(Arrays.toString(arr1));
		
		
//		nth righy shift
		
		int n=2;
		for(int j=0; j<n; j++)
		{
			int temp = arr1[arr1.length-1];
			
			for(int i = arr1.length-1; i>0; i--)
			{
				arr1[i] = arr1[i-1];
			}
			
			arr1[0] = temp;
		}
		
		System.out.println(Arrays.toString(arr1));
	}
}
