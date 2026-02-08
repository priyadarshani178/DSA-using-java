//Take integer inputs till the user enters 0 and print the largest number from all.
package com.khusi;

import java.util.Scanner;

public class largestuntil0 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int max=0;

        while (true) {
            int n = sc.nextInt();
            if (n == 0) {
                break;
            }
            if(n>max){
                max=n;
            }
        }
        System.out.println(max);
    }
}
