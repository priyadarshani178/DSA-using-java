//Calculate Electricity Bill
package com.khusi;

import java.util.Scanner;

public class electricbill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter units consumed");
        int n = sc.nextInt();
        double bill;
        double fixcharge= 50;
        if (n <= 100) {
            bill = n*1.50;
        }
        else if (n<=200){
            bill=100*1.50+(200-n)*2.50;
        }
        else if (n<=300){
            bill=100*1.50+100*2.50+(300-n)*4.00;
        }
        else {
            bill=100*1.50+100*2.50+(n-200)*4.00;
        }
        bill = bill+fixcharge;
        System.out.println("The bill is: "+bill);
    }
}
