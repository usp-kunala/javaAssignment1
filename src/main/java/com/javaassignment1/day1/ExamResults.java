package com.javaassignment1.day1;
import java.util.Scanner;

public class ExamResults {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int marks= sc.nextInt();
	        int attendence = sc.nextInt();
	        if(marks>=50){
	            if(attendence>=75){
	            System.out.println("pass");
	            }
	            else{
	                System.out.println("Fail");
	            }
	        }
	        else{
	            System.out.println("fail");
	        }
	}
}
