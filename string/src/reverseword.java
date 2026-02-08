import java.util.Arrays;

public class reverseword {
    public static void main(String[] args) {
        String s = "i am a girl";
        System.out.println("String:"+s);
        String[] words = s.split(" ");
        System.out.println("Before: " + Arrays.toString(words));
        String[] reversed = reversewords(words);
        System.out.println("After: " + Arrays.toString(reversed));
        String result = String.join(" ", reversed);
        System.out.println("Result: " + result);
    }
    public static String[] reversewords(String[] words ) {
        int n = words.length;
        String[] result = new String[n];
        int j = 0;
        for (int i = n - 1; i >= 0; i--) {
            result[j] = words[i];
            j++;
        }
        return result;
    }
}
