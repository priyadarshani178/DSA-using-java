//Perimeter Of Parallelogram
package com.khusi;

import java.util.Scanner;

public class periparallelogram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the side1 of the parallelogram");
        double side1 = input.nextDouble();
        System.out.println("Enter the side2 of the parallelogram");
        double side2 = input.nextDouble();
        double peri = 2 * (side1 + side2);
        System.out.println("The perimeter of the parallelogram is " + peri);
    }
}
