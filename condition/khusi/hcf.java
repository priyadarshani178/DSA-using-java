package com.khusi;

import java.util.Scanner;

public class hcf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        int a = sc.nextInt();
        System.out.println("Enter the second number: ");
        int b = sc.nextInt();
        while(b!=0){
            int c= a%b;
            a=b;
            b=c;
        }
        System.out.println("HCF of 2 given number is: "+a);
    }
}
