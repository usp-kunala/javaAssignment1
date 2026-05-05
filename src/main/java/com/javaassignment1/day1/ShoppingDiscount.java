package com.javaassignment1.day1;
import java.util.*;

public class ShoppingDiscount {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int purchaseAmnt= sc.nextInt();
	        double discount=0;
	      
	        if(purchaseAmnt>=5000){
	            System.out.println("discount is 30%");
	            discount=purchaseAmnt*0.30;
	            System.out.println(discount);
	        }
	        else if(purchaseAmnt>=3000){
	            System.out.println("discount is 20%");
	            discount=purchaseAmnt*0.20;
	            System.out.println(discount);
	        }
	        else if(purchaseAmnt>= 1000){
	            System.out.println("discount is 10%");
	            discount=purchaseAmnt*0.10;
	            System.out.println(discount);
	        }
	        else{
	            System.out.println("no discount");
	        }
	        double totalAmnt=purchaseAmnt-discount;
	        System.out.println("Total: " +totalAmnt);
	    }
	


}
