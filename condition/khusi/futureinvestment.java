//Future Investment Value
package com.khusi;

import java.util.Scanner;

public class futureinvestment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Principal amount : ");
        double p = sc.nextDouble();
        System.out.println("Enter the Annual interest rate : ");
        double r = sc.nextDouble();
        System.out.println("Enter the Number of times interest is compounded per year : ");
        double n = sc.nextDouble();
        System.out.println("Enter the Number of years : ");
        int t = sc.nextInt();
        double c = Math.pow((1+((r/100)/n)),(n*t));
        double fv = p * c;
        System.out.println("The future value of the investment is "+fv);

    }
}
