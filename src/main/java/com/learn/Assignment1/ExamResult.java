package com.learn.Assignment1;
 
import java.util.Scanner;
 
public class ExamResult {
 
    public static void main(String[] args) {
 
        Scanner scanner = new Scanner(System.in);
 
        System.out.println("Enter marks:");
        int marks = scanner.nextInt();
 
        System.out.println("Enter attendance:");
        int attendance = scanner.nextInt();
 
        if (marks >= 50 && attendance >= 75) {
 
            System.out.println("Pass");
 
        }
        else {
 
            System.out.println("Fail");
        }
 
        scanner.close();
    }
}