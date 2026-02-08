//Calculate Distance Between Two Points
package com.khusi;

import java.util.Scanner;

public class distance2point {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the point1 x1 and y1");
        double x1 = sc.nextDouble();
        double y1 =sc.nextDouble();
        System.out.println("Enter the point2 x2 and y2");
        double x2 =sc.nextDouble();
        double y2 =sc.nextDouble();
        double distance = Math.sqrt((x1-x2)*(x1-x2)+(y1-y2)*(y1-y2));
        System.out.println("The distance is "+distance);
    }
}
