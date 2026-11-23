import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};

    static int N, ans;
    static boolean[][] visited;
    static int[][] map;
    static Set<Integer> set_nums = new HashSet<>();
    static List<Integer> list_nums;

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        N = Integer.parseInt(br.readLine());
        ans = -1;

        map = new int[N][N];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
                set_nums.add(map[i][j]);
            }
        }
        list_nums = new ArrayList<>(set_nums);

        for (int i = 0; i < list_nums.size(); i++) {
            solution(list_nums.get(i));
        }

        System.out.println(ans);


    }

    static void solution(int n) {

        visited = new boolean[N][N];

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (map[i][j] < n) visited[i][j] = true;
            }
        }

        int temp_ans = 0;

        // --- BFS 구현
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (!visited[i][j]) {
                    bfs(i, j); // 들어갔다는건 true 영역이 있다는 것
                    temp_ans++;
                }
            }
        }

        if (temp_ans > ans) {
            ans = temp_ans;
        }
    }

    static void bfs(int r, int c) {
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{r, c});
        visited[r][c] = true;

        while (!q.isEmpty()) {
            int[] temp = q.poll();
            int nr = temp[0];
            int nc = temp[1];
            for (int i = 0; i < 4; i++) {
                int pr = nr + dr[i];
                int pc = nc + dc[i];
                if (pr >= 0 && pc >= 0 && pr < N && pc < N) {
                    if (!visited[pr][pc]) {
                        q.add(new int[]{pr, pc});
                        visited[pr][pc] = true;
                    }
                }
            }
        }

    }


}
