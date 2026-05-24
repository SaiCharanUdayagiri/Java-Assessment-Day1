
package com.learn.Assignment1;import java.util.Scanner;
 
public class AvgMarks {
 
    public static void main(String args[]) {
 
        Scanner sc = new Scanner(System.in);
 
        System.out.println("Enter number of students:");
 
        int marks = sc.nextInt();
 
        int arr[] = new int[marks];
 
        System.out.println("Enter all marks:");
 
        for (int i = 0; i < marks; i++) {
 
            arr[i] = sc.nextInt();
        }
 
        int sum = 0;
 
        int highest = arr[0];
 
        for (int i = 0; i < marks; i++) {
 
            sum = sum + arr[i];
 
            if (arr[i] > highest) {
 
                highest = arr[i];
            }
        }
 
        double avg = (double) sum / marks;
 
        int count = 0;
 
        // Count students above average
        for (int i = 0; i < marks; i++) {
 
            if (arr[i] > avg) {
 
                count++;
            }
        }
 
        System.out.println("Average = " + avg);
 
        System.out.println("Highest marks = " + highest);
 
        System.out.println("Students scored above average = " + count);
 
        sc.close();
    }
}