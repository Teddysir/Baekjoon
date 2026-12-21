import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static int N, ans;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        ans = -1;

        int[] nums = new int[11];
        int[] fruits = new int[N];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            int num = Integer.parseInt(st.nextToken());
            fruits[i] = num;
        }


        int left = 0;
        for (int right = 0; right < N; right++) {

            nums[fruits[right]]++;

            while (!twoKindFruitChecker(nums)) {
                nums[fruits[left]]--;
                left++;
            }

            ans = Math.max(ans, countFruits(nums));

        }


        System.out.println(ans);

    }


    static boolean twoKindFruitChecker(int[] nums) {
        int count = 0;
        for (int i = 1; i <= 10; i++) {
            if (nums[i] != 0) count++;
        }

        return count <= 2;
    }

    static int countFruits(int[] nums) {

        int num = 0;
        for (int i = 1; i <= 10; i++) {
            num += nums[i];
        }

        return num;
    }


}
