package com.javaassignment1.day1;

public class FindCommon {
	public static void main(String[] args) {
        int[] a={1,2,3,4};
        int[] b={3,4,2,5};
     
        for(int i : a){
            for(int j : b){
               if(i==j){
                 System.out.print(i + " ");
                 break;
               } 
            }
        }
    }
}
