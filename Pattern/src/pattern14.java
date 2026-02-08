//Enter the no of rows5
//        A
//        B C
//        D E F
//        G H I J
//        K L M N O

import java.util.Scanner;
class pattern14 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the no of rows");
        int n=sc.nextInt();
        char ch='A';
        for (int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print(ch+" ");
                ch+=1;
            }
            System.out.println();
        }
    }
}