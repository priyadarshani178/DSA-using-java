public class reversestring {
    public static void main(String[] args) {
        String s="abcdefg";
        System.out.println(reverse(s));
    }
    public static String reverse(String s){
        String temp="";
        for(int i=s.length()-1;i>=0;i--){
            temp = temp + s.charAt(i);
        }
        return temp;
    }
}
