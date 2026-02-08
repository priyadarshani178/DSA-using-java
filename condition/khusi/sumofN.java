package com.khusi;

import java.util.Scanner;

public class sumofN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the total numbers ");
        int n = sc.nextInt();
        double sum =0;
        for(int i= 0;i<n;i++){
            System.out.println("enter number : " +i);
            double num = sc.nextDouble();
            sum= sum+num;
        }
        System.out.println("The sum is"+sum);
    }
}
