import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static int[] dx = {1, -1, 0, 0};
    static int[] dy = {0, 0, 1, -1};
    static boolean[][] visited;
    static int[][] map;
    static int R, C, K;
    static int ans;
    static ArrayList<Integer> ans_list = new ArrayList<>();

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();

        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        map = new int[R + 1][C + 1];
        visited = new boolean[R + 1][C + 1];

        for (int i = 0; i < K; i++) {
            st = new StringTokenizer(br.readLine());
            int c1 = Integer.parseInt(st.nextToken()); // 0-
            int r1 = Integer.parseInt(st.nextToken()); // 2
            int c2 = Integer.parseInt(st.nextToken()); // 4
            int r2 = Integer.parseInt(st.nextToken()); // 4

            for (int j = r1; j < r2; j++) {
                for (int k = c1; k < c2; k++) {
                    visited[j][k] = true;
                }
            }
        }

        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                if (!visited[i][j]) {
                    ans_list.add(solution(i, j));
                    ans++;
                }
            }
        }
        Collections.sort(ans_list);
//        ans_list.sort(Collections.()); // 역정렬

        sb.append(ans).append("\n");

        for (int i = 0; i < ans_list.size(); i++) {
            sb.append(ans_list.get(i)).append(" ");
        }
        System.out.println(sb);

//        for (int i = 0; i < R; i++) {
//            for (int j = 0; j < C; j++) {
////                sb.append(map[i][j]).append(" ");
//                sb.append(visited[i][j]).append(" ");
//            }
//            sb.append("\n");
//        }
//
//        System.out.println(sb);
    }


    static int solution(int r, int c) {
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{r, c});
        visited[r][c] = true;
        int count = 1;

        while (!q.isEmpty()) {
            int[] temp = q.poll();
            int dr = temp[0];
            int dc = temp[1];

            for (int i = 0; i < 4; i++) {
                int nr = dr + dy[i];
                int nc = dc + dx[i];

                if (nr >= 0 && nc >= 0 && nr < R && nc < C) {
                    if (!visited[nr][nc]) {
                        visited[nr][nc] = true;
                        q.add(new int[]{nr, nc});
                        count++;
                    }
                }
            }
        }
        return count;
    }
}
