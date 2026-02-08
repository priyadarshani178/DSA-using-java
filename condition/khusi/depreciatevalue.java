//Calculate Depreciation of Value
package com.khusi;

import java.util.Scanner;

public class depreciatevalue {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the initial value");
        int initial = sc.nextInt();
        System.out.println("enter the depreciation rate");
        double rate = sc.nextInt();
        System.out.println("enter the no of years");
        int years = sc.nextInt();
        double value = initial* Math.pow((1-rate/100),years);
        System.out.println("Your answer is "+value);
    }
}
