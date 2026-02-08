//Perimeter Of Circle
package com.khusi;

import java.util.Scanner;

public class pericircle {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the radius of the circle");
        double r=sc.nextDouble();
        double peri = 2 * Math.PI *r;
        System.out.println("The perimeter of the circle is " + peri);
    }
}
