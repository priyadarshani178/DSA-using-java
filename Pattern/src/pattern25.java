//         *
//        ***
//       *****
//       *******
//       *********
//       *********
//        *******
//         *****
//         ***
//          *
class pattern25 {
    public static void main(String[] args) {
        int n=5;
        for (int i=1; i<=n; i++) {
            for(int k=1;k<=n-i;k++){
                System.out.print(" ");
            }
            for(int j=0;j<=(2*i-2);j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i=n; i>=1; i--) {
            for(int k=1;k<=n-i;k++){
                System.out.print(" ");
            }
            for(int j=0;j<=(2*i-2);j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}