//Input currency in rupees and output in USD.
package com.khusi;

import java.util.Scanner;

public class ruppeetousd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter money in form of ruppee");
        double money = sc.nextDouble();
        double rate = 0.011;
        double usd = money * rate;
        System.out.println(money + " ruppees is equal to " + usd + "USD");
    }
}
