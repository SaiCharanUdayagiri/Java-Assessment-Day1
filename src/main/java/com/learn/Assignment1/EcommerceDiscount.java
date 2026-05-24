package com.learn.Assignment1;
 
import java.util.Scanner;
 
public class EcommerceDiscount {
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        System.out.print("Enter number of products: ");
 
        int n = sc.nextInt();
 
        double[] prices = new double[n];
 
        System.out.println("Enter product prices:");
 
        for (int i = 0; i < n; i++) {
 
            prices[i] = sc.nextDouble();
        }
 
        double total = 0;
 
        for (int i = 0; i < n; i++) {
 
            total += prices[i];
        }
 
        double discount = 0;
 
        // Example discount logic
        if (total > 5000) {
 
            discount = total * 0.20; // 20% discount
        }
        else if (total > 2000) {
 
            discount = total * 0.10; // 10% discount
        }
 
        double finalAmount = total - discount;
 
        System.out.println("Total Amount: " + total);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + finalAmount);
 
        sc.close();
    }
}