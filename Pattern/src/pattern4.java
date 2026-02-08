//Enter the number of rows 3
//        1 2 3
//        4 5 6
//        7 8 9
//
//        16 15 14
//        13 12 11
//        10 9 8

import java.util.Scanner;
class pattern4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows");
        int n = sc.nextInt();
        int c=1;
        int c1= 16;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(c+" ");
                c=c+1;
            }
            System.out.println(" ");
        }
        System.out.println();

        for (int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(c1+" ");
                c1=c1-1;
            }
            System.out.println(" ");
        }
    }
}