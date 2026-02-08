package com.khusi;

import java.util.Scanner;

public class ifelseifloop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the salary");
        int salary = sc. nextInt();
        if(salary > 20000){
            salary = salary + 3000;
        }
        else if(salary > 10000) {
            salary = salary + 2000;
        }
        else{
            salary = salary + 1000;
        }
        System.out.println("salary is :"+salary);
    }
}
