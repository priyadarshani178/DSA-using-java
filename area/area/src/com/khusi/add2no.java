//Addition Of Two Numbers
package com.khusi;

import java.util.Scanner;

public class add2no {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number");
        double a = sc.nextDouble();
        System.out.println("Enter the second number");
        double b= sc.nextDouble();
        double sum = a+b;
        System.out.println("The addition of two number"+sum);



    }
}
