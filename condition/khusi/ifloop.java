package com.khusi;

public class ifloop {
    public static void main(String[] args) {
        /*
        syntax of if statement
        if(condition(boolean expression{t/f})){
            s.o.p( "o/p")
        }
        else{
            s.o.p("o/p")
        }
         */
        int salary = 34567;
        if (salary > 10000) {
            salary = salary + 2000;
        }
        else{
            salary = salary + 1000;
        }
        System.out.println("bonus salary is : " + salary);
    }
}