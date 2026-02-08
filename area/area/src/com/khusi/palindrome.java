//To find out whether the given String is Palindrome or not.
package com.khusi;

import java.util.Scanner;
public class palindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int n=sc.nextInt();
        int rev=0;
        int temp = n;
        while(temp!=0){
            rev= (rev * 10) + (temp % 10);
            temp = temp/10;
        }
        if(rev==n){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not palindrome");
        }

    }
}
