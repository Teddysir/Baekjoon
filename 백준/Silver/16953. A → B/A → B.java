import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static long B, ans;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        ans = Integer.MAX_VALUE;
        long A = Long.parseLong(st.nextToken());
        B = Integer.parseInt(st.nextToken());

        solution(A, 1);

        if (ans == Integer.MAX_VALUE) {
            System.out.println(-1);
        } else {
            System.out.println(ans);
        }
    }

    static void solution(long num, int count) {

        if (num > B) return;

        if (num == B) {
            ans = Math.min(count, ans);
            return;
        }

        solution(num * 2, count + 1);

        StringBuilder sb = new StringBuilder();
        sb.append(num).append(1);
        long next = Long.parseLong(String.valueOf(sb));
        solution(next, count + 1);
    }
}
