//Reverse A String In Java
package com.khusi;

import java.sql.SQLOutput;
import java.util.Scanner;

public class reversestring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string");
        String str = sc.nextLine();
        String rev = "";
        int len = str.length();
        for(int i=len-1;i>=0;i--){
            System.out.println(str.charAt(i));
            rev=rev+str.charAt(i);
        }
        System.out.println(rev);
    }
}
