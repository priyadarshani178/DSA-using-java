//Calculate Commission Percentage
package com.khusi;

import java.util.Scanner;

public class commission {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the total sales");
        double totalsale = sc.nextDouble();
        System.out.println("Enter the commission earned");
        double earned = sc.nextDouble();
        double percentage = (earned/totalsale)*100;
        System.out.println("Your Commission Percentage is "+percentage);
    }
}
