import java.io.*;
import java.util.*;



public class Main {


    static List<List<Integer>> graph;
    static int N;
    static int answer;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        graph = new ArrayList<>();
        for (int i=0; i<=N; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());

            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());

            graph.get(x).add(y);

        }
        answer = 0;
        bfs(1);
        if(answer == 0) {
            System.out.println(-1);
            return;
        }
        System.out.println(answer);

    }
    public static void bfs(int start) {
        boolean[] visited = new boolean[N+1];

        Queue<int[]> q = new ArrayDeque<>();
        q.add(new int[] {start, 0});
        visited[start] = true;

        while(!q.isEmpty()) {
            int[] cur = q.poll();

            if(cur[0] == N) {
                answer = cur[1];
                return;
            }

            for (int next : graph.get(cur[0])) {
                if (!visited[next]) {
                    visited[next] = true;
                    q.add(new int[] {next, cur[1] + 1});
                }
            }
        }
    }
}