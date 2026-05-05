package com.javaassignment1.day1;

public class RotateArray {
	public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int k = 2;
        int n = arr.length;
        k=k%n;
        int [] a=new int[n];
     
        for(int i=0; i< n-k ;i++){
            a[i]=arr[i+k];
               } 
               for(int i=0; i<k; i++){
                   a[n-k+1]=arr[i];
               }
               for(int x:a){
                   System.out.print(x + " ");
               }
    }
}
