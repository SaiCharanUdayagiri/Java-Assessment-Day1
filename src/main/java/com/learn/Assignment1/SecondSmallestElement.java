
package com.learn.Assignment1; 
import java.util.Arrays;
import java.util.Scanner;
 
public class SecondSmallestElement {
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        System.out.println("Enter the number of elements:");
 
        int n = sc.nextInt();
 
        int arr[] = new int[n];
 
        System.out.println("Enter array elements:");
 
        for (int i = 0; i < n; i++) {
 
            arr[i] = sc.nextInt();
        }
 
        System.out.println(Arrays.toString(arr));
 
        int min = arr[0];
 
        int pos = 0;
 
        for (int i = 1; i < n; i++) {
 
            if (arr[i] < min) {
 
                min = arr[i];
 
                pos = i;
            }
        }
 
        System.out.println("Smallest element is: " + min);
 
        System.out.println("Position is: " + pos);
 
        sc.close();
    }
}
 