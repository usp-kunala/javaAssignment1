package com.javaassignment1.day1;
import java.util.Scanner;

public class VotingEligibility {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int age=sc.nextInt();
		if(age>100) {
			System.out.println("Invalid Age");
		}else if(age>=18) {
			System.out.println("Eligible");
		}
		else {
			System.out.println("Not Eligible");
		}
	}

}
