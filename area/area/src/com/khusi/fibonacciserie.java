//To calculate Fibonacci Series up to n numbers.
package com.khusi;

import java.util.Scanner;

public class fibonacciserie {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of terms you want to fibonacci");
        int n = sc.nextInt();
        int a=0,b=1;
        for(int i=0; i<n; i++){
            System.out.println(a);
            int c=a+b;
            a=b;
            b=c;
        }
    }
}
