public class rotatestring {
    public static void main(String[] args) {
        String s1="aab";
        String s2="aba";
        boolean found=false;
        if (s1.length() == s2.length()) {
            for (int i = 0; i <= s1.length(); i++) {
                if (s1.equals(s2)) {
                    found = true;
                    break;
                }
                char last = s1.charAt(s1.length() - 1);
                s1 = s1.substring(0, s1.length() - 1);
            }
        }
            System.out.println(found);
    }
}
