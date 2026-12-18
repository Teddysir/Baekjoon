import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static int N, M, B;
    static int[][] map;

    static int ans_time, ans_height;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();

        N = Integer.parseInt(st.nextToken()); // Height
        M = Integer.parseInt(st.nextToken()); // Vertical
        B = Integer.parseInt(st.nextToken()); // 갖고있는 블럭

        ans_time = Integer.MAX_VALUE;
        ans_height = -1;
        map = new int[N][M];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        for (int i = 0; i <= 256; i++) {
            // target = i
            int[][] cur_map = new int[N][M];

            for (int n = 0; n < N; n++) {
                cur_map[n] = Arrays.copyOf(map[n], map[n].length);
            }

            int block = B;
            int time = 0;

            for (int n = 0; n < N; n++) {
                for (int m = 0; m < M; m++) {

                    if (cur_map[n][m] < i) {
                        // TODO 블럭을 추가해야할떄
                        int addBlock = i - cur_map[n][m];
                        cur_map[n][m] += addBlock;
                        block -= addBlock;
                        time += addBlock;

                    } else if (cur_map[n][m] > i) {
                        // TODO 블럭을 감소해야할때
                        int removeBlock = cur_map[n][m] - i;
                        cur_map[n][m] -= removeBlock;
                        block += removeBlock;
                        time += (2 * removeBlock);
                    }
                }
            }

            if (block >= 0) {
                if (ans_time == time) {
                    ans_height = Math.max(ans_height, cur_map[0][0]);
                } else if (ans_time > time) {
                    ans_time = time;
                    ans_height = Math.max(ans_height, cur_map[0][0]);
                }
            }

        }
        sb.append(ans_time).append(" ").append(ans_height);
        System.out.println(sb);

//        System.out.println(Arrays.deepToString(map));
    }


}
