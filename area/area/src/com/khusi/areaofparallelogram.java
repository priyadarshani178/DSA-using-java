//Area Of Parallelogram
package com.khusi;

import java.util.Scanner;

public class areaofparallelogram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the height of the parallelogram: ");
        double h = input.nextDouble();
        System.out.print("Enter the base of the parallelogram: ");
        double b = input.nextDouble();
        double area = h * b;
        System.out.println("The area of the parallelogram is " + area);
    }
}
