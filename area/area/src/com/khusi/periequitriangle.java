//Perimeter Of Equilateral Triangle
package com.khusi;

import java.util.Scanner;

public class periequitriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the side of triangle");
        double side = input.nextInt();
        double peri = 3 * side;
        System.out.println("The perimeter of the equilateral triangle is " + peri);
    }
}
