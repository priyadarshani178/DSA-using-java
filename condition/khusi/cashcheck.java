package com.khusi;

import java.util.Scanner;

public class cashcheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch =sc.next().trim().charAt(0);
        System.out.println(ch);
//        System.out.println(sc.next());
        if(ch >= 'a' && ch <= 'z'){
            System.out.println("lowercase");
        }
        else {
            System.out.println("uppercase");
        }

    }
}
