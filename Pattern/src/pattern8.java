//Enter the number of rows: 5
//        1
//        2 3
//        3 4 5
//        4 5 6 7
//        5 6 7 8 9

import java.util.Scanner;
class pattern8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();
        for (int i=1;i<=n;i++){
            int c=i;
            for(int j=1;j<=i;j++){
                System.out.print(c +" ");
                c=c+1;

            }

            System.out.println(" ");
        }
    }
}