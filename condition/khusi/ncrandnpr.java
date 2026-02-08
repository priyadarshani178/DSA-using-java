//Find Ncr & Npr
package com.khusi;

import java.util.Scanner;

public class ncrandnpr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the total no of items");
        int n = sc.nextInt();
        System.out.println("Enter the no of items to choose");
        int r = sc.nextInt();
        int fact =1;
        int fact2=1;
        int fact3=1;
        for(int i=1;i<=n;i++)
        {
            fact=fact*i;
        }
        for(int i=1;i<=r;i++)
        {
            fact2=fact2*i;
        }
        int s=n-r;
        for (int i=1;i<=s;i++)
        {
            fact3=fact3*i;
        }
        int npr = fact /fact3;
        int ncr = fact/(fact2*fact3);
        System.out.println(npr);
        System.out.println(ncr);
    }

}
