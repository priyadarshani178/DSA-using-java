//Write a program to print whether a number is even or odd
// also take input from the user

package com.khusi;

import java.util.Scanner;

public class evenodd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int t= sc.nextInt();
        if (t%2==0){
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }
    }
}
