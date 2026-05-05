package com.javaassignment1.day1;
import java.util.Scanner;

public class CharacterTypeCheck {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char ch=sc.next().charAt(0);
		if((ch>='a' && ch<='z')||( ch>='A' && ch<='Z')) {
			System.out.println(ch+ " is Alphabet");
		}
		else if(ch>='0' && ch<='9') {
			System.out.println(ch+ " is Digit");
		}
		else {
			System.out.println(ch+ " is a Special Character");
		}
	}

}
