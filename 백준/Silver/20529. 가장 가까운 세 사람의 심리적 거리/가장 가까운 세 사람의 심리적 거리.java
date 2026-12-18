import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static int T;
    static String[] trueMBTI = {"E", "S", "T", "J"};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;
        T = Integer.parseInt(br.readLine());

        for (int i = 0; i < T; i++) {

            int ans = Integer.MAX_VALUE;
            List<boolean[]> list = new LinkedList<>();
            int N = Integer.parseInt(br.readLine());

            st = new StringTokenizer(br.readLine());

            if (N > 32) {
                sb.append(0).append("\n");
                continue;
            }

            for (int j = 0; j < N; j++) {

                String mbti = st.nextToken();
                String[] split_mbti = mbti.split("");
                boolean[] user_mbti = new boolean[4];


                for (int k = 0; k < 4; k++) {
                    if (trueMBTI[k].equals(split_mbti[k])) {
                        user_mbti[k] = true; // trueMBTI랑 같으면 true -> boolean true, true, false, true -> ESFJ
                    }
                }

                list.add(user_mbti); // 유저 추가
            }


            for (int a = 0; a < N - 2; a++) {
                boolean[] a_user = list.get(a);

                for (int b = a + 1; b < N - 1; b++) {
                    boolean[] b_user = list.get(b);

                    for(int c = b+1; c <N; c++){
                        boolean[] c_user = list.get(c);
                        int distance = 0;

                        for (int k = 0; k < 4; k++) {
                            if (a_user[k] != b_user[k]) {
                                distance++;
                            }
                            if(a_user[k] != c_user[k]) {
                                distance++;
                            }
                            if(b_user[k] != c_user[k]) {
                                distance++;
                            }
                        }

                        ans = Math.min(ans, distance);

                    }

                }
            }

            sb.append(ans).append("\n");

        }

        System.out.println(sb);


    }
}
