//Calculate Average Marks
package com.khusi;

import java.util.Scanner;

public class avgmarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of subjects:");
        int n = sc.nextInt();
        String[] name = new String[n];
        double[] marks = new double[n];
        double sum = 0;
        for(int i = 0; i < n; i++){
            System.out.println("Enter subject name" + (i+1) + ":");
            name[i] = sc.next();
            System.out.println("enter marks"+(i+1));
            marks[i] = sc.nextInt();
            sum = sum + marks[i];
        }
        for(int i = 0; i < n; i++){
            System.out.println(name[i] + ":" +marks[i]);
        }
        System.out.println("The average marks is:"+sum/n);
    }
}
