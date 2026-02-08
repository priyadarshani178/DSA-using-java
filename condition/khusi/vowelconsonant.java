//Java Program Vowel Or Consonant
package com.khusi;

import java.util.Scanner;

public class vowelconsonant {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the alphabet");
        char ch = sc.next().toLowerCase().charAt(0);

        if(ch>='a' && ch<='z'){
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                System.out.println(ch+ " is a vowel ");
            }
            else{
                System.out.println(ch+ " is a consonant ");
            }
        }
        else{
            System.out.println("Invalid input");
        }
    }
}
