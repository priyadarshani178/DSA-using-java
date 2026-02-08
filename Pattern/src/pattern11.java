//Enter the no of columns5
//        A B C D E
//        F G H I J
//        K L M N O
//        P Q R S T
//        U V W X Y

import java.util.Scanner;
class pattern11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the no of columns");
        int n=sc.nextInt();
        char ch='A';
        for (int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(ch+" ");
                ch+=1;
            }
            System.out.println();
        }
    }
}