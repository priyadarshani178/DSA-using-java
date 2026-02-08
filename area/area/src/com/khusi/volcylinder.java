//Volume Of Cylinder
package com.khusi;

import java.util.Scanner;

public class volcylinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius of a cylinder");
        float r = sc.nextInt();
        System.out.println("Enter the height of the cylinder");
        float h = sc.nextInt();
        double volume = Math.PI * r * r * h;
        System.out.printf("%.3f", volume);
    }
}
