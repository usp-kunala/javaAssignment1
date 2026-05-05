package com.javaassignment1.day1;

public class LargestNumberInArray {
	public static void main(String[] args) {
        int[] arr={100,20,300,50,900};
        int max = arr[0];
        int index = 0;
        
        for(int i = 1; i<arr.length; i++){
            if(arr[i]>max){
                max = arr[i];
                index = i;
            }
        }
        System.out.println("largest: "+max + " Index:" + index);
    }
}
