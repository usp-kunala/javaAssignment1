package com.javaassignment1.day1;
import java.util.Scanner;

public class OddOrEven {
	    public static void main(String[] args) {
	    	Scanner sc=new Scanner(System.in);
	    	int number=sc.nextInt();
	    	if(number==0) System.out.println("Zero");
	    	else if(number%2==0){
	    		System.out.println(number + " is even");
	    	}
	    	else{
	    		System.out.println(number + " is odd");
	    	}
	    }
}
