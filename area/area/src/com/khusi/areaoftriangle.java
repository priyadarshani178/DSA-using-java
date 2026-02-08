//Area Of Triangle with 3 different side
package com.khusi;
import java.util.Scanner;

public class areaoftriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the side1 of the triangle: ");
        double a = input.nextDouble();
        System.out.print("Enter the side2 of the triangle: ");
        double b = input.nextDouble();
        System.out.print("Enter the side3 of the triangle: ");
        double c = input.nextDouble();
        double s = (a + b +c)/2;
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        System.out.println("The area of the triangle is: " + area);
    }
}
