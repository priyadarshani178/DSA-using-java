//Write a program to input principal, time, and rate (P, T, R)
// from the user and find Simple Interest.

package com.khusi;

import java.util.Scanner;

public class simpleinterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Interest Rate");
        double rate = sc.nextDouble();
        System.out.println("Enter Time Period");
        float time = sc.nextFloat();
        System.out.println("Enter Principal Amount");
        double amount = sc.nextDouble();
        double SI = (rate * amount * time) / 100;
        System.out.println("Simple Interest is "+SI);
    }

}
