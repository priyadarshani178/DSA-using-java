//Volume Of Pyramid
package com.khusi;

import java.util.Scanner;

public class volpyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the base of the pyramid");
        double base = sc.nextDouble();
        System.out.println("Enter the height of the pyramid");
        double height = sc.nextDouble();
        double vol = ((1.0/3.0)*base*base*height);
        System.out.println("The volume of the pyramid is "+vol);
    }
}
