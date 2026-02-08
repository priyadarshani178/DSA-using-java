//power
package com.khusi;

import java.util.Scanner;

public class power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the base value");
        int base = sc.nextInt();
        System.out.println("enter the exponent value");
        int exponent = sc.nextInt();
        double power = Math.pow(base,exponent);
        System.out.println("Your answer is "+power);
    }
}
