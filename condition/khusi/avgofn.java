//Calculate Average Of N Numbers.


import java.util.Scanner;

public class avgofn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int sum=0;
        int c=0;
        while(true){
            int n=sc.nextInt();
            c=c+1;
            if(n==0){
                break;
            }
            sum=sum+n;
        }
        int avg=sum/(c-1);
//        System.out.println(sum);
//        System.out.println(c);
        System.out.println("The average is "+avg);
    }

}
