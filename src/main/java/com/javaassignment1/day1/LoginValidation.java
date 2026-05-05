package com.javaassignment1.day1;
import java.util.Scanner;

public class LoginValidation {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter Username: ");
		String username=sc.next().toLowerCase() ;
		System.out.print("Enter Password: ");
		String password=sc.next();
		
		if(username.equals("admin") && password.equals("1234")) {
			System.out.println("Login Successful");
		}
		else {
			System.out.println("Invalid Credentials");
		}
		
		}

}
