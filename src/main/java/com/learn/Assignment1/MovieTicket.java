package com.learn.Assignment1;
 
import java.util.Scanner;
 
public class MovieTicket {
 
    public static void main(String[] args) {
 
        Scanner scanner = new Scanner(System.in);
 
        System.out.println("Enter age:");
 
        int age = scanner.nextInt();
 
        if (age <= 12) {
 
            System.out.println("Price is 100");
 
        } 
        else if (age <= 60) {
 
            System.out.println("Price is 200");
 
        } 
        else {
 
            System.out.println("Price is 120");
        }
 
        scanner.close();
    }
}
 