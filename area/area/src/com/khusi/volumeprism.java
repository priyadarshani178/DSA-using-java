//Volume Of Prism
package com.khusi;

import java.util.Scanner;

public class volumeprism {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the base of the prism ");
        double base = input.nextDouble();
        System.out.println("Enter the height of the prism ");
        double height = input.nextDouble();
        double volume = (base * height);
        System.out.println("The volume of the cone is " + volume);
    }
}
