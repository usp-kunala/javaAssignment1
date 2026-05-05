package com.javaassignment1.day1;
import java.util.Scanner;

public class MovieTicketPricing {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int age= sc.nextInt();
	        if(age<12){
	            System.out.println("Ticket price : 100");
	            }
	        else if(age>=12 && age<= 60){
	            System.out.println("Ticket price : 200");
	        }
	        else{
	            System.out.println(" Ticket price : 120");
	        }
	    }
}
