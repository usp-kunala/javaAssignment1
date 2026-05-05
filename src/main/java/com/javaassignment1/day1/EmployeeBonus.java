package com.javaassignment1.day1;
import java.util.Scanner;

public class EmployeeBonus {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int salary = sc.nextInt(); 
	        double Exp = sc.nextDouble();
	        double bonus=0;
	        if(Exp>=10){
	            System.out.println("Employee Bonus:20%");
	            bonus=0.20;
	            bonus*=salary;
	        }
	        else if(Exp >=5 && Exp<10){
	            System.out.println("Employee Bonus:10%");
	            bonus=0.10;
	            bonus*=salary;
	        }
	        else if(Exp>=1 && Exp<=4){
	            System.out.println("Employee Bonus:5%");
	            bonus=0.05;
	            bonus*=salary;
	        }
	        else if(Exp<1){
	            System.out.println("No Bonus");
	        }else {
	        	System.out.println("Invalid experience");
	        }
	        double totalsalary=(bonus+salary);
	        System.out.println("Bonus: " +bonus);
	        System.out.println("Total Salary: " +totalsalary);
	    }
}

