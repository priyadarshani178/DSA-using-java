//Perimeter Of Square
package com.khusi;

import java.util.Scanner;

public class perisquare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the side of the square:");
        double side = input.nextDouble();
        double peri = 4 * side;
        System.out.println("The perimeter of the square is " + peri);
    }
}
