import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {


    /***
     * 학생 수가 N이니까 배열은 N+1까지만 만든다 1~N
     * int[N+1][N+1] -> 그리고 1부터 N까지 돌린다. DFS를 -> 이떄 비교를 해서 Count 작은걸로 갱신해준다.
     * 자기 본인을 제외하고 나머지 값중
     */
    static int N;
    static boolean[][] can_visited;
    static int[][] arr;
    static int[] ans_arr;
    static int ans, ans_count;
    static int temp_count;

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        N = Integer.parseInt(br.readLine()); // 학생 수

        ans_arr = new int[N + 1];
        can_visited = new boolean[N + 1][N + 1];

        ans = Integer.MAX_VALUE; // 정답을 최대값으로 설정

        while (true) {

            st = new StringTokenizer(br.readLine());

            int A = Integer.parseInt(st.nextToken());
            int B = Integer.parseInt(st.nextToken());

            if (A == -1 && B == -1) {
                break; // 기저조건
            }
            can_visited[A][B] = can_visited[B][A] = true;

        }

        ////


        for (int i = 1; i <= N; i++) {
            solution(i);
        }


        int temp_small = Integer.MAX_VALUE;

        for (int i = 1; i <= N; i++) {
            if (ans_arr[i] < temp_small) temp_small = ans_arr[i];
        }
        //// 아래는 정답 출력
        for (int i = 1; i <= N; i++) {
            if (ans_arr[i] == temp_small) ans_count++;
        }

        sb.append(temp_small).append(" ").append(ans_count).append("\n");

        for (int i = 1; i <= N; i++) {
            if (ans_arr[i] == temp_small) {
                sb.append(i).append(" ");
            }
        }

        System.out.println(sb);

    }
    static void solution(int start) {

        arr = new int[N + 1][N + 1];

        for (int i = 1; i <= N; i++) {
            Arrays.fill(arr[i], Integer.MAX_VALUE);
        }

        arr[start][start] = 0;

        dfs(start, start, 0);

        int max = 0;

        for (int i = 1; i <= N; i++) {
            max = Math.max(max, arr[start][i]);
        }

        ans_arr[start] = max;
    }

    static void dfs(int start, int cur, int cur_count) {

        for (int i = 1; i <= N; i++) {

            if (can_visited[cur][i]) {

                if (arr[start][i] > cur_count + 1) {

                    arr[start][i] = cur_count + 1;

                    dfs(start, i, cur_count + 1);
                }
            }
        }
    }
//    static void solution(int start) {
//        arr = new int[N + 1][N + 1];
//        for (int i = 1; i <= N; i++) {
//            Arrays.fill(arr[i], Integer.MAX_VALUE);
//        }
//        for (int i = 1; i <= N; i++) {
//            arr[i][i] = 0;
//        }
//        int max = Integer.MIN_VALUE;
//
//        for (int i = 1; i <= N; i++) {
//            if (can_visited[start][i] || can_visited[i][start]) {
//                if (i != start) {
//                    arr[start][i] = arr[i][start] = 1;
//                    dfs(i, 1);
//                }
//            }
//
//        }
////        System.out.println(Arrays.deepToString(arr));
//
//
//        for (int i = 1; i <= N; i++) {
//            for (int j = 1; j <= N; j++) {
//                if (can_visited[i][j]) {
//                    if (max < arr[i][j]) {
//                        if (arr[i][j] != 0) {
//                            max = arr[i][j];
//                        }
//                    }
//                }
//            }
//        }
//
//        ans_arr[start] = max;
//
//    }
//
//    static void dfs(int cur, int cur_count) {
//
//
//        for (int i = 1; i <= N; i++) {
//
//            if (can_visited[i][cur]) {
//                if (arr[i][cur] > cur_count) {
//                    arr[i][cur] = cur_count;
//                    dfs(i, cur_count + 1);
//                }
//            }
//
//            if (can_visited[cur][i]) {
//                if (arr[cur][i] > cur_count + 1) {
//                    arr[cur][i] = cur_count;
//                    dfs(i, cur_count + 1);
//                }
//            }
//
//        }
//    }

}
