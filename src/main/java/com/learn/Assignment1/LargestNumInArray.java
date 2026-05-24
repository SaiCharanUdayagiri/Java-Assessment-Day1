package com.learn.Assignment1;
import java.util.Scanner;
 
public class LargestNumInArray {
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        System.out.println("Enter number of elements:");
 
        int n = sc.nextInt();
 
        int[] arr = new int[n];
 
        System.out.println("Enter array elements:");
 
        for (int i = 0; i < n; i++) {
 
            arr[i] = sc.nextInt();
        }
 
        int max = arr[0];
 
        int pos = 0;
 
        for (int i = 1; i < n; i++) {
 
            if (arr[i] > max) {
 
                max = arr[i];
 
                pos = i;
            }
        }
 
        System.out.println("Largest number = " + max);
 
        System.out.println("Position = " + pos);
 
        sc.close();
    }
}