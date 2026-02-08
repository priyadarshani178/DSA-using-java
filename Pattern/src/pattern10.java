import java.util.Scanner;
class pattern10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the no of columns");
        int n=sc.nextInt();
        for (int i=0;i<n;i++){
            char ch=(char)('A'+i);
            for(int j=0;j<n;j++){
                System.out.print(ch+" ");
            }
            System.out.println();
        }
    }
}