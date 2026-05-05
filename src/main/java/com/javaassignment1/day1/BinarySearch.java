package com.javaassignment1.day1;

public class BinarySearch {
	public static int binarySearch(int [] arr, int target){
        int low = 0;
        int high = arr.length-1;
        while (low<=high){
            int mid = low+(high-low)/2;
            if(arr[mid]== target) return mid;
            if(arr[mid]<target) low= mid+1;
            else high=mid-1;
        }
        return -1;
    }
    public static void main(String[] args) {
        int [] numbers={1,2,3,4,5,6};
        int target=4;
        int resultIndex = binarySearch(numbers,target);
        if(resultIndex != -1){
            System.out.println("element "+ target + " found at index: " +resultIndex);
        }
        else{
            System.out.println("element " + target + " not found in the array");
        }
    }
}
