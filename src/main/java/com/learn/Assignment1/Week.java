package com.learn.Assignment1;
import java.util.Scanner;
public class Week {
	   public static void main(String[] args) {
	     Scanner scanner = new Scanner(System.in);
	        int dayNumber;

	            dayNumber = scanner.nextInt();

	            
	            if (dayNumber == 0) {
	                System.out.println("Invalid");
	                
	            }

	           
	            if (dayNumber < 1 || dayNumber > 7) {
	                System.out.println("Number must be between 1 and 7.");
	                
	            }

	          
	            switch (dayNumber) {
	                case 1:
	                    System.out.println("Monday");
	                    break;
	                case 2:
	                    System.out.println("Tuesday");
	                    break;
	                case 3:
	                    System.out.println("Wednesday");
	                    break;
	                case 4:
	                    System.out.println("Thursday");
	                    break;
	                case 5:
	                    System.out.println("Friday");
	                    break;
	                case 6:
	                    System.out.println("Saturday");
	                    break;
	                case 7:
	                    System.out.println("Sunday");
	                    break;
	            }
	        }

	      
	    }
	


