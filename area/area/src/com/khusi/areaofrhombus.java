//Area Of Rhombus
package com.khusi;

import java.sql.SQLOutput;
import java.util.Scanner;

public class areaofrhombus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the length of diagonal1 of the rhombus:");
        double d1 = input.nextDouble();
        System.out.println("Enter the length of diagonal2 of the rhombus:");
        double d2 = input.nextDouble();
        double area =  ( d1 * d2) / 2;
        System.out.println("The area of the parallelogram is " + area);
    }
}
