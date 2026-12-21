
import java.io.*;
import java.util.*;



public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());


        String[][] str = new String[N][M];
        boolean[] visited1 = new boolean[N];
        boolean[] visited2 = new boolean[M];
        for (int i=0; i<N; i++) {
            String[] s = br.readLine().split("");
            for (int j=0; j<M; j++) {
                str[i][j] = s[j];
                if (str[i][j].equals("X")) {
                    visited1[i] = true;
                    visited2[j] = true;
                }
            }
        }
        int result1 =0, result2 = 0;
        for (int i=0; i<N; i++) {
            if (!visited1[i]) {
                result1++;
            }
        }
        for (int i=0; i<M; i++) {
            if (!visited2[i]) {
                result2++;
            }
        }
        System.out.println(Math.max(result1, result2));



    }
}