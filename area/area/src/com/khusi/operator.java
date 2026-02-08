//Take in two numbers and an operator (+, -, *, /) and
// calculate the value. (Use if conditions)
package com.khusi;

import java.util.Scanner;

public class operator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st number:");
        double num1 = sc.nextDouble();
        System.out.println("Enter 2nd number:");
        double num2 = sc.nextDouble();
        if (num1>num2){
            double add = num1 + num2;
            System.out.println("Addition is "+add);
            double div = num1 / num2;
            System.out.println("Division is "+div);
        }
        else {
            double sub = num2 - num1;
            System.out.println("Subtraction is "+sub);
            double mul = num2 * num1;
            System.out.println("Multiplication is "+mul);
        }
    }
}
