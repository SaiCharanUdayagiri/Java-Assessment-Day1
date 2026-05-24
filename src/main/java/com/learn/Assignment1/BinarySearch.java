package com.learn.Assignment1;
import java.util.Scanner;
 
public class BinarySearch {
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        int[] arr = {10, 20, 30, 40, 50, 60, 70};
 
        System.out.println("Enter element:");
 
        int element = sc.nextInt();
 
        int low = 0;
        int high = arr.length - 1;
 
        boolean found = false;
 
        while (low <= high) {
 
            int mid = (low + high) / 2;
 
            if (arr[mid] == element) {
 
                System.out.println("Element found");
 
                found = true;
                break;
            }
 
            else if (element < arr[mid]) {
 
                high = mid - 1;
            }
 
            else {
 
                low = mid + 1;
            }
        }
 
        if (!found) {
 
            System.out.println("Element not found");
        }
 
        sc.close();
    }
}