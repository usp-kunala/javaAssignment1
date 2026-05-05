package com.javaassignment1.day1;

public class SecondSmallest {
	public static void main(String[] args) {
        int[] arr={100,20,300,50,900};
       
        int second= 0;
        int smallest=arr[0];
        int index = 0;
        
        for(int i = 1; i<arr.length; i++){
            if(arr[i]<smallest){
                second = smallest;
                smallest = arr[i];
                index = i;
            }else if(arr[i]< second && arr[i]!=smallest){
                second = arr[i];
                index =i;
            }
        }
        System.out.println("Second Smallest is: " + second +"  Index: " + index);
    }
}
