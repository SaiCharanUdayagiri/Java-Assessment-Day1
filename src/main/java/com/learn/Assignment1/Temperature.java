package com.learn.Assignment1; 
import java.util.Scanner;
 
public class Temperature {
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        System.out.println("Enter temperature:");
 
        int temp = sc.nextInt();
 
        if (temp > 35) {
 
            System.out.println("Very Hot");
 
        }
        else if (temp > 25) {
 
            System.out.println("Warm");
 
        }
        else if (temp > 15) {
 
            System.out.println("Cool");
 
        }
        else {
 
            System.out.println("Cold");
        }
 
        sc.close();
    }
}