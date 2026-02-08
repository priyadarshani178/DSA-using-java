//Take integer inputs till the user enters 0 and print the sum of all numbers
package com.khusi;

import java.util.Scanner;

public class sumuntil0 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int sum= 0;
        while(true){
            int n = sc.nextInt();
            if(n==0){
                break;
            }
            sum=sum+n;
        }
        System.out.println(sum);
    }
}
