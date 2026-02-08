package com.khusi;

public class reverse {
    public static void main(String[] args) {
        int a=23587;
        int temp =a;
        int rev=0;
        while(temp!=0){
            int rem = temp%10;
            rev=rev*10+rem;
            temp=temp/10;
        }
        System.out.println(rev);
    }
}
