package com.javaassignment1.day1;

public class CountEvenOdd {
	public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int even= 0;
        int odd = 0;
        
        for(int i : arr){
            if(i%2==0)even++;
            else odd++;
        }
        System.out.println("Even numbers present are: " + even);
        System.out.println("Odd numbers present are: " + odd);
	}
}
