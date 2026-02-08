package com.khusi;

import java.util.Scanner;

public class repetance {
    public static void main(String[] args) {
        int a =1275727;
        int temp = a;
        int c=0;
        while(temp!=0){
            int rem = temp%10;
            if(rem == 7){
                c=c+1;
            }
            temp=temp/10;
        }
        System.out.println(c);
    }
}
