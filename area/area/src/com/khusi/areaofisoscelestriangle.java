//Area Of Isosceles Triangle with 2 same side and 1 different
package com.khusi;

import java.util.Scanner;

public class areaofisoscelestriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the base of the triangle: ");
        double b = input.nextDouble();
        System.out.print("Enter the height of the triangle: ");
        double h = input.nextDouble();
        double area = (b * h) / 2;
        System.out.println("The area of the triangle is: " + area);
    }
}
