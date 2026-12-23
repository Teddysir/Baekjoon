import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static int T;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;
        T = Integer.parseInt(br.readLine());

        for (int t = 0; t < T; t++) {

            int k = Integer.parseInt(br.readLine());

            TreeMap<Integer, Integer> treeMap = new TreeMap<>();
            for (int c = 0; c < k; c++) {
                st = new StringTokenizer(br.readLine());

                String oper = st.nextToken();
                int num = Integer.parseInt(st.nextToken());

                if (oper.equals("I")) {
                    treeMap.put(num, treeMap.getOrDefault(num, 0) + 1);
                }

                if (oper.equals("D")) {

                    if (!treeMap.isEmpty()) {

                        if (num == 1) {
                            int tempKey = treeMap.lastKey();

                            if (treeMap.get(tempKey) == 1) {
                                treeMap.remove(tempKey);
                            } else if (treeMap.get(tempKey) >= 2) {
                                treeMap.put(tempKey, treeMap.get(tempKey) - 1);
                            }
                        } else if (num == -1) {
                            int tempKey = treeMap.firstKey();

                            if (treeMap.get(tempKey) == 1) {
                                treeMap.remove(tempKey);
                            } else if (treeMap.get(tempKey) >= 2) {
                                treeMap.put(tempKey, treeMap.get(tempKey) - 1);
                            }
                        }

                    }
                }
            }

            if (treeMap.isEmpty()) {
                sb.append("EMPTY").append("\n");
            } else {
                sb.append(treeMap.lastKey()).append(" ").append(treeMap.firstKey()).append("\n");
            }

        }
        System.out.println(sb);

    }

}



