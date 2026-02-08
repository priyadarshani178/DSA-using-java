//Volume Of Sphere
package com.khusi;

import java.util.Scanner;

public class volsphere {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius of the sphere");
        double r = sc.nextInt();
        double vol =((4.0/3.0)*Math.PI*r*r*r);
        System.out.println("The volume of the sphere is "+vol);


    }
}
