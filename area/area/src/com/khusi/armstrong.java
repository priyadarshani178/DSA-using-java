//To find Armstrong Number between two given number.
package com.khusi;

import java.util.Scanner;

public class armstrong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter 1st number");
        int a=sc.nextInt();
        System.out.println("enter 2nd number");
        int b=sc.nextInt();
        System.out.println("armstrong no b/w a and b are");

        for(int i=a; i<=b; i++){
            int n=i, d=0;
            double s=0;
            int temp=n;

            while(temp!=0) {
                d = d + 1;
                temp = temp / 10;
            }
            temp=n;
            while(temp != 0){
                s = s + Math.pow(temp % 10, d);
                temp=temp/10;
            }
            if(s==i){
                System.out.println(i);
            }
        }
    }
}
