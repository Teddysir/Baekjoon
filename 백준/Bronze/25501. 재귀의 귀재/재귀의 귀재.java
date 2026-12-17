import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static int recursion(String s, int l, int r) {
        count++;
        if (l >= r) return 1;
        else if (s.charAt(l) != s.charAt(r)) return 0;
        else return recursion(s, l + 1, r - 1);
    }

    public static int isPalindrome(String s) {
        return recursion(s, 0, s.length() - 1);
    }

    static int T, count;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        T = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < T; i++) {
            String temp = br.readLine();
            count = 0;
            sb.append(isPalindrome(temp));
            sb.append(" ").append(count).append("\n");
        }

        System.out.println(sb);

//        System.out.println("ABBA: " + isPalindrome("ABBA"));
//        System.out.println("ABC: " + isPalindrome("ABC"));
    }
}
