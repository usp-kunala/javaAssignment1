package com.javaassignment1.day1;
import java.util.Scanner;

public class TemperatureAdvice {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		double temperature=sc.nextDouble();
		
		if(temperature>35) {
			System.out.println("Very Hot");
		}else if(temperature>=25 && temperature<=35) {
			System.out.println("Warm");
		}else if(temperature>=15 && temperature<=24) {
			System.out.println("Cool");
		}else if(temperature<15) {
			System.out.println("Cold");
		}else {
			System.out.println("Entered Invalid Temperature");
		}
	}

}
