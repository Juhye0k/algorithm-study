import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());

        List<Integer> list = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            int num = Integer.parseInt(st.nextToken());

            list.add(list.size() - num, i);
        }

        StringJoiner sj = new StringJoiner(" ");

        for (int student : list) {
            sj.add(String.valueOf(student));
        }

        System.out.println(sj);
    }
}