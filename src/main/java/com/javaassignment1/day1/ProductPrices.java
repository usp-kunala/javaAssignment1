package com.javaassignment1.day1;

public class ProductPrices {
	 public static void main(String[] args) {
	        double[] prices={100,200,300,400,500};
	     
	        for(double p : prices){
	            double newPrice = p - (p*0.10);
	            System.out.println(newPrice + " ");
	        }
	    }
}
