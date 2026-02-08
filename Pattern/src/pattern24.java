//        1 2 3 4 5 5 4 3 2 1
//        1 2 3 4 * * 4 3 2 1
//        1 2 3 * * * * 3 2 1
//        1 2 * * * * * * 2 1
//        1 * * * * * * * * 1

class pattern24 {
    public static void main(String[] args) {
        int n=5;
        for (int i=n; i>=1; i--) {
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            for (int s=0; s<(n-i)*2;s++) {
                System.out.print("* ");
            }
            for (int j=i; j>=1;j--) {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}


//right side
//        54321
//         4321
//          321
//           21
//            1
//class Main {
//    public static void main(String[] args) {
//        int n=5;
//        for (int i = n; i >= 1; i--){
//            for (int s = 0; s < n - i; s++){
//                System.out.print(" ");
//            }
//            for (int j = i; j >= 1; j--) {
//                System.out.print(j);
//            }
//            System.out.println();
//        }
//    }
//}

//left side
//12345
//1234
//123
//12
//1
//class Main {
//    public static void main(String[] args) {
//        int n=5;
//        for (int i=0;i<n;i++){
//            for(int j=1;j<=n-i;j++){
//                System.out.print(j);
//            }
//            System.out.println();
//        }
//    }
//}
