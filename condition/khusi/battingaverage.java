package com.khusi;

import java.util.Scanner;

public class battingaverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the total score");
        int score = sc.nextInt();
        System.out.println("Please enter the times out");
        int out = sc.nextInt();
        if(out==0){
            System.out.println("high");
        }
        else{
            double total = score/out;
            System.out.println("batting average is "+total);
        }
    }
}
