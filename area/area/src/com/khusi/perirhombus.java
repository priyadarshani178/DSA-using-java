//Perimeter Of Rhombus
package com.khusi;

import java.util.Scanner;

public class perirhombus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the length of the rhombus: ");
        double length = input.nextDouble();
        double peri = 4 * length ;
        System.out.println("The perimeter of the rhombus is " + peri);
    }
}
