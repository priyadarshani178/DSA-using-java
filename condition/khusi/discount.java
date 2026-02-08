//Calculate Discount Of Product.
package com.khusi;

import java.util.Scanner;

public class discount {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the original price");
        double price = sc.nextDouble();
        System.out.println("Enter the discount percentage");
        double discount = sc.nextDouble();
        double amount = price*(discount/100);
        double finalprice = price-amount;
        System.out.println("Your price is "+finalprice);
    }
}
