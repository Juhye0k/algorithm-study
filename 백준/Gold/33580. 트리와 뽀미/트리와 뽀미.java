import java.io.*;
import java.util.*;


public class Main {


    static int N;
    static List<List<Integer>> graph;
    static int answer;
    static int[] ar;
    static int T;
    public static void main(String[] args) throws IOException {
        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        T = Integer.parseInt(st.nextToken());

        answer = Integer.MIN_VALUE;

        graph = new ArrayList<>();
        for (int i=0; i<=N; i++) {
            graph.add(new ArrayList<>());
        }

        for(int i=0; i<N-1; i++) {
            st = new StringTokenizer(br.readLine());

            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        st = new StringTokenizer(br.readLine());

        ar = new int[T];
        for (int t=0; t<T; t++) {
            int num = Integer.parseInt(st.nextToken());
            ar[t] = num;
        }


        int[][] dp = new int[T][N+1];

        dp[0][ar[0]] = 1;
        // 시간 돌리기 
        for (int t=1; t<T; t++) {
            
            for (int i=1; i<=N; i++) {
                // 현재 위치에 머무르기
                int next1 = ar[t] == i ? 1 : 0;
                dp[t][i] = Math.max(dp[t][i],dp[t-1][i] + next1);
                
                // 인접한 장소로 이동
                for (int j : graph.get(i)) {
                    int nextValue = ar[t] == j ? 1 : 0;
                    dp[t][j] = Math.max(dp[t][j], dp[t-1][i] + nextValue);
                }
            }
        }

        for(int i=1; i<=N; i++) {
            answer = Math.max(answer, dp[T-1][i]);
        }
        System.out.println(answer);
    }

}