package com.khusi;

import java.util.Scanner;

public class fibo {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int a=0 , b=1;
//        System.out.println(a);
        for(int i=1;i<n;i++){
//            System.out.println(b);
            int temp = b;
            b=a+b;
            a= temp;
        }
        System.out.println(b);
    }
}
