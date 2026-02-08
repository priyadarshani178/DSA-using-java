//public class palindrome {
//    public static void main(String[] args) {
//        String s="abcba";
//        System.out.println(isPalindrome(s));
//    }
//    public static boolean isPalindrome(String s){
//        int start=0;
//        int end=s.length()-1;
//        while(start<end){
//            if(s.charAt(start)!=s.charAt(end)){
//                return false;
//            }
//            start++;
//            end--;
//        }
//        return true;
//    }
//}
public class palindrome {
    public static void main(String[] args) {
        int i = 123454321;
        String s=String.valueOf(i);
        System.out.println(isPalindrome(s));
    }
    public static boolean isPalindrome(String s){
        int start=0;
        int end=s.length()-1;
        while(start<end){
            if(s.charAt(start)!=s.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}
