package com.javaassignment1.day1;

public class PalindromeOrNot {
	public static boolean isPalindrome(int[]arr) {
		int left = 0;
		int right = arr.length-1;
		
		while(left<right) {
			if(arr[left]!=arr[right]) 
				return false;
			left++;
			right--;
		}
		return true;
	}
	public static void main(String[] args) {
		int [] array= {1,2,3,2,1};
		boolean result=isPalindrome(array);
		System.out.println(result);
	}

}
