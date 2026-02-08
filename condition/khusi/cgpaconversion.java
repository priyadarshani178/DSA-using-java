//Calculate CGPA Java Program
package com.khusi;

import java.util.Locale;
import java.util.Scanner;

public class cgpaconversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Your marks are in percentage or GPS");
        String value = sc.nextLine().toLowerCase();
        System.out.println("enter the total subjects");
        int sub= sc.nextInt();
        double sum=0;
        if(value.equals("gps")){
            for(int i=0;i<sub;i++){
                System.out.println("enter the subject "+(i+1)+"GPS");
                double gps=sc.nextDouble();
                sum=sum+gps;
            }
            double cgpa= sum/sub;
            System.out.println("your cgpa is"+cgpa);
        }
        if(value.equals("percentage")){
            for(int i=0;i<sub;i++){
                System.out.println("enter the subject "+(i+1)+"marks");
                double marks=sc.nextDouble();
                sum=sum+marks;
            }
            double avg =sum/sub;
            double cgpa= avg/9.5;
            System.out.println("Your cgpa is"+cgpa);
        }
    }
}
