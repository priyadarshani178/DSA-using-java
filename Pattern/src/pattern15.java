//Enter the number of rows : 5
//        A
//        B C
//        C D E
//        D E F G
//        E F G H I

import java.util.Scanner;
class pattern15 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number of rows : ");
        int n=sc.nextInt();
        for (int i=0;i<n;i++){
            char ch=(char)('A'+i);
            for(int j=0;j<=i;j++){
                System.out.print(ch+" ");
                ch+=1;
            }
            System.out.println();
        }
    }
}