import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static int N;
    static PriorityQueue<Integer> min_pq = new PriorityQueue<>(Collections.reverseOrder());
    static PriorityQueue<Integer> max_pq = new PriorityQueue<>();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        N = Integer.parseInt(br.readLine());

        for (int i = 0; i < N; i++) {

            int input = Integer.parseInt(br.readLine());

            if (input == 0) {

                if (!min_pq.isEmpty() && !max_pq.isEmpty()) { // 둘다 안비어있으면
                    int min = Math.abs(min_pq.peek()); // 절대값 비교해서
                    int max = Math.abs(max_pq.peek());

                    if (min == max) {
                        sb.append(min_pq.poll()).append("\n");
                    } else if (min < max) {
                        sb.append(min_pq.poll()).append("\n");
                    } else {
                        sb.append(max_pq.poll()).append("\n");
                    }
                    continue;
                }

                if (min_pq.isEmpty() && max_pq.isEmpty()) {
                    sb.append(0).append("\n");
                    continue;
                }

                if (min_pq.isEmpty()) {
                    sb.append(max_pq.poll()).append("\n");
                    continue;
                }

                if (max_pq.isEmpty()) {
                    sb.append(min_pq.poll()).append("\n");
                    continue;
                }

            } else {
                if (input < 0) {
                    min_pq.add(input);
                } else {
                    max_pq.add(input);
                }
            }
        }

        System.out.println(sb);
    }


}
