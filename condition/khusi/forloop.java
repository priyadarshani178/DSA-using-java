package com.khusi;

import java.util.Scanner;

public class forloop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        for(int i = 1; i <= 50; i++ ){
//            System.out.print(i+"\t");
//        }
//        System.out.println("/n");
//
//        System.out.println("enter tha value of n");
//        int n = sc.nextInt();
//        for(int i = 1; i <= n; i++ ){
//            System.out.print(i+"\t");
//        }

//        int i = 0;
//        while(i<=5){
//            System.out.print(i+"\t");
//            i=i+1;
//        }
        int n =1 ;
        do{
            System.out.print(n+"\t");
            n++;
        }while(n <=5);

    }
}
