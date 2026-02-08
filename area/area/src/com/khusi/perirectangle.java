//Perimeter Of Rectangle
package com.khusi;

import java.util.Scanner;

public class perirectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the rectangle");
        double length = sc.nextDouble();
        System.out.println("Enter the width of the rectangle");
        double width = sc.nextDouble();
        double peri = 2 * (length + width);
        System.out.println("The perimeter of the rectangle is " + peri);
    }
}
