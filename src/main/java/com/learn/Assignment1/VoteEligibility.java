package com.learn.Assignment1;

import java.util.Scanner;

public class VoteEligibility{

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the student's mark: ");
        int age = scanner.nextInt();
        if(age>100)
        	System.out.println("INVALID AGE");
        else if (age >= 18) {
            System.out.println("Eligible to VOTE");
        } else {
            System.out.println("NOT Eligible to VOTE");
        } 
    }
}

