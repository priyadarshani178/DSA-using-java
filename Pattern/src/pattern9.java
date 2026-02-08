//Enter the no of rows5
//        1
//        2 1
//        3 2 1
//        4 3 2 1
//        5 4 3 2 1

import java.util.Scanner;
class pattern9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the no of rows");
        int n= sc.nextInt();
        for (int i=1;i<=n;i++){
            int c=i;
            for(int j=1;j<=i;j++){
                System.out.print(c +" ");
                c=c-1;

            }
            System.out.println(" ");
        }
    }
}