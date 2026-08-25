package com.qsp;

public class PalindromeArray {

	public static void main(String[] args) {
		
		
		int[] arr = {1,2,3,2,1};
		
//		for(int i=0; i<arr.length; i++)
//		{
//			int num = arr[i];
//			int n =  num;
//			int rev=0;
//			
//			while (num != 0) {
//				int rem = num % 10;
//				rev = rev*10 + rem;
//				num/=10;
//			}
//			
////			arr[i] = rev;
//			
//			if(rev ==arr[i])
//			{
//				System.out.println("Palin");
//			}
//			else
//			{
//				System.out.println("not palin");
//			}
//		}
		
		
		int left = 0;
		int right = arr.length-1;
		boolean isPalin = true;
		while(left<right)
		{
			if(arr[left] != arr[right])
			{
				isPalin	=false;
				break;
			}
			left++;
			right--;
		}
		
		if(isPalin)
		{
			System.out.println("Palindrome");
		}
		else {
			System.out.println("not a palindrome");
		}
	}
}
