package com.learn.Assignment1;


import java.util.Scanner;

public class EvenOrOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter the number: ");
	        int number = scanner.nextInt();
	        if(number==0)
	        	System.out.println("ZERO");
	        else if(number%2==0) {
	        	System.out.println("EVEN");
	             }
	        else {
	        	System.out.println("ODD");
	        }
	        
	        	
	        
	        	

	}

}

