
import java.io.*;
import java.util.*;



public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[][] ar = new int[n][m];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < m; j++) {
                ar[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        int result = 0;
        for (int i=0; i<m; i++) {
            for (int j=i+1; j<m; j++) {
                for (int k=j+1; k<m; k++) {
                    int currentTotal = 0;

                    for (int p=0; p<n; p++) {
                        int best = Math.max(ar[p][i], Math.max(ar[p][j], ar[p][k]));
                        currentTotal += best;
                    }
                    result = Math.max(result, currentTotal);
                }
            }
        }
        System.out.println(result);
    }




}