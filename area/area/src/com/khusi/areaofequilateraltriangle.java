//Area Of Equilateral Triangle
package com.khusi;

import java.util.Scanner;

public class areaofequilateraltriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the side of the triangle: ");
        double s = input.nextDouble();
        double area = (Math.sqrt(3)/4) * (s*s);
        System.out.println("The area of the triangle is " + area);
    }
}
