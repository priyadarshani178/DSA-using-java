//Compound Interest Java Program
package com.khusi;

import java.util.Scanner;

public class compoundinterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the principle value");
        double p= sc.nextDouble();
        System.out.println("Enter the interest rate");
        double i= sc.nextDouble();
        System.out.println("Enter the time period");
        double t= sc.nextDouble();
        double amount = p*Math.pow((1+(i/100)),t);
        System.out.println("Your amount is "+amount);
        double ci = amount-p;
        System.out.println("Your compound interest is "+ci);

    }
}
