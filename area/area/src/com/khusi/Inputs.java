package com.khusi;

import java.util.Scanner;

public class Inputs {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
//        int rollno= input.nextInt();
//        System.out.println("your roll no is"+rollno);

//        int a= 123_456;
//        System.out.println(a);

//        String name = input.next();
//        System.out.println(name);

//        float marks =input.nextFloat();
//        System.out.println(marks);

        //typecasting
//        int num= (int)(65.75);
//        System.out.println(num);
//
//        int a = 210;
//        byte b= (byte)(a);
//        System.out.println(b);

//        byte a = 10;
//        byte b = 20;
//        byte c = 50;
//        int d = a*b/c;
//        System.out.println(d);

//        int no = 'a';
//        System.out.println(no);

        byte b = 32;
        char c = 'a';
        short s= 1000;
        int i = 300000;
        float f = 5.673f;
        double d = 0.1234;
        double res = (f * b) + (i / c) -(d-s);
        System.out.println((f * b) + " " +(i / c) + " " +(d-s));
    }
}
