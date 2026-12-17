import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static int N;
    static String[] arr = {"STRAWBERRY", "BANANA", "LIME", "PLUM"};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        HashMap<String, Integer> map = new HashMap<>();
        N = Integer.parseInt(br.readLine());
        map.put("STRAWBERRY", 0);
        map.put("BANANA", 0);
        map.put("LIME", 0);
        map.put("PLUM", 0);

        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String temp = st.nextToken();
            int tempNum = Integer.parseInt(st.nextToken());

//            map.put(temp, map.getOrDefault(temp, map.get(temp) + tempNum));
            map.put(temp, map.getOrDefault(temp, 0) + tempNum);
        }
        String ans = "NO";
        for(String str : arr) {
            int num = map.get(str);
            if(num == 5) {
                ans = "YES";
                break;
            }
        }
        System.out.println(ans);

    }
}
