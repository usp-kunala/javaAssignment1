package com.javaassignment1.day1;
import java.util.Scanner;

public class EmployeeBonus {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int salary = sc.nextInt(); 
	        int Exp = sc.nextInt();
	        if(Exp>=10){
	            System.out.println("Employee Bonus:20%");
	        }
	        else if(Exp >=5 && Exp<10){
	            System.out.println("Employee Bonus:10%");
	        }
	        else if(Exp>=1 && Exp<=4){
	            System.out.println("Employee Bonus:5%");
	        }
	        else if(Exp<1){
	            System.out.println("No Bonus");
	        }
	        else{
	            System.out.println();
	        }
	    }
}

