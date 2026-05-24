package com.learn.Assignment1;

import java.util.Scanner;

class EmployeeBonus {
    public static void main(String[] args) {
        //int salary=100000;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the Salary ");
        int salary= scanner.nextInt();
        System.out.print("Enter the Experience ");
        int exp= scanner.nextInt();
        //int exp=3;
        if(exp<5 && exp>1){
            int finasal=salary*5/100+salary;
            System.out.println(finasal+ " is the final salary");
        }
        else if(exp>5 && exp<10){
            int finasal=salary*10/100+salary;
            System.out.println(finasal+ " is the final salary");
        }
        else if(exp==10){
            int finasal=salary*20/100+salary;
            System.out.println(finasal+ " is the final salary");
        }
        else if(exp==1){
            System.out.println("The bonus is zero");
        }
    }
}
