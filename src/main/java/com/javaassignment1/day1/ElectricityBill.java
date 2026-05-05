package com.javaassignment1.day1;
import java.util.*;

public class ElectricityBill {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int units= sc.nextInt();
	        if(units<=100){
	            System.out.println(units * 2);
	        }
	        else if(units<=300){
	            System.out.println((100 * 2) + (units-100)*3);
	        }
	        else{
	            System.out.println((100* 2) + (200 * 3) + (units-300) *5);
	        }
	}
}
