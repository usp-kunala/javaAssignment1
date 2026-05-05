package com.javaassignment1.day1;

public class StudentMarks {
	public static void main(String[] args) {
        int[] marks={90,70,100,40,50};
        int sum=0, max = marks[0];
     
        for(int i : marks){
            sum += i;
               if(i>max){
                   max = i;
               }
        }
               double avg = (double) sum/marks.length;
               int count = 0;
               for(int i : marks){
                   if(i>avg) count++;
               }
                 System.out.println("Average: " + avg);
                 System.out.println("Highest: " + max);
                  System.out.println("Above Average count: " + count);
                 
               } 
}
