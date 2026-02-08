//Enter the no of rows5
//        A B C D E
//        B C D E F
//        C D E F G
//        D E F G H
//        E F G H I

import java.util.Scanner;
class pattern12 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the no of rows");
        int n=sc.nextInt();
        for (int i=0;i<n;i++){
            char ch=(char)('A'+i);
            for(int j=0;j<n;j++){
                System.out.print(ch+" ");
                ch+=1;
            }
            System.out.println();
        }
    }
}