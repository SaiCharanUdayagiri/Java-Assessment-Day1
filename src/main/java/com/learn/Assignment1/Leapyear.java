package com.learn.Assignment1;

import java.util.Scanner;

public class Leapyear {

	    public static void main(String[] args) {
	    	Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter the year ");
	        int a= scanner.nextInt();
	        if(a%4==0 && a%100!=0)
	        System.out.println(a+ " is a leap year");
	        else
	        System.out.println(a+ "Not a leap year");
	    }
	

}
