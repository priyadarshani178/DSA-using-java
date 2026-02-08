//Volume Of Cone Java Program
package com.khusi;

import java.util.Scanner;

public class volumecone {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the radius of the cone: ");
        double radius = input.nextDouble();
        System.out.print("Enter the height of the cone: ");
        double height = input.nextDouble();
        double volume = ( Math.PI * radius * radius * height )/3;
        System.out.println("The volume of the cone is " + volume);
    }
}
