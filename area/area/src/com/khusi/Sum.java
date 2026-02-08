//Addition Of Two Numbers
package com.khusi;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n1= input.nextInt();
        int n2= input.nextInt();

        int s= n1+n2;
        System.out.println("the sum is"+s);
    }
}
