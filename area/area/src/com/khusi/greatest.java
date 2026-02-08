//Take 2 numbers as input and print the largest number.
package com.khusi;

import java.util.Scanner;

public class greatest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st number:");
        double num1 = sc.nextDouble();
        System.out.println("Enter 2nd number:");
        double num2 = sc.nextDouble();
        if (num1>num2){
            System.out.println(num1+ " is greater than " + num2);
        }
        else{
            System.out.println(num2+ " is greater than " + num1);
        }
    }
}
