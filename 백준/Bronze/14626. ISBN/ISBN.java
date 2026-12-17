import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        String temp = br.readLine();
        String[] arr = temp.split("");

        boolean check = false;
        int sum = 0;
        int m = Integer.parseInt(arr[12]);

        for (int i = 0; i <= 11; i++) {
            if (arr[i].equals("*")) {
                if (i % 2 == 1) { // 짝수번째면 true
                    check = true;
                }
            }

            if (!arr[i].equals("*")) {
                if (i % 2 == 0) {
                    sum += Integer.parseInt(arr[i]);
                } else {
                    sum += (Integer.parseInt(arr[i]) * 3);
                }
            }
        }
        
        int result = (10 - (sum + m) % 10) % 10;

        if(check) {
            result = (result * 7) % 10;
        }
        System.out.println(result);
    }
}
