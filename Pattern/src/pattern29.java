//            1
//           212
//          32123
//         4321234
//        543212345

class pattern29 {
    public static void main(String[] args) {
        int n=5;
        for (int i=1; i<=n; i++) {
            for(int k=1;k<=n-i;k++){
                System.out.print(" ");
            }
            for(int j=i;j>1;j--){
                System.out.print(j);
            }
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}

//right side
//        1
//        12
//        123
//        1234
//        12345
//class Main {
//    public static void main(String[] args) {
//        int n=5;
//        for (int i=1; i<=n; i++) {
//            // for(int k=1;k<=n-i;k++){
//            //     System.out.print(" ");
//            // }
//            for(int j=1;j<=i;j++){
//                System.out.print(j);
//            }
//            System.out.println();
//        }
//    }
//}

//left side
//             2
//            32
//            432
//           5432
//class Main {
//    public static void main(String[] args) {
//        int n=5;
//        for (int i=1; i<=n; i++) {
//            for(int k=1;k<=n-i;k++){
//                System.out.print(" ");
//            }
//            for(int j=i;j>1;j--){
//                System.out.print(j);
//            }
//            System.out.println();
//        }
//    }
//}