import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static int a, b, c;
    static int sameCount, sameNum, maxNum;


    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        a = Integer.parseInt(st.nextToken());
        b = Integer.parseInt(st.nextToken());
        c = Integer.parseInt(st.nextToken());
        int[] count = new int[7];
        int[] nums = new int[3];
        nums[0] = a;
        nums[1] = b;
        nums[2] = c;

        for (int i = 0; i < 3; i++) {
            count[nums[i]]++;
        }

        for (int i = 1; i <= 6; i++) {
            sameCount = Math.max(sameCount, count[i]);
            if (count[i] >= 2) {
                sameNum = i;
            }
            if (count[i] >= 1) {
                maxNum = Math.max(maxNum, i);
            }
        }

        if (sameCount == 3) {
            System.out.println(10000 + sameNum * 1000);
        } else if (sameCount == 2) {
            System.out.println(1000 + sameNum * 100);
        } else {
            System.out.println(maxNum * 100);
        }

    }


}
