import java.io.*;
import java.util.*;



public class Main {

    static List<List<Integer>> graph;
    static final int MOD = 1_000_000_007;
    static int N;
    static Set<List<Integer>> answer;
    static int[] dist;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        // 지점의 개수 N
        N = Integer.parseInt(st.nextToken());
        // 도로의 개수 M
        int M = Integer.parseInt(st.nextToken());

        graph = new ArrayList<>();
        for (int i=0; i<=N; i++) {
            graph.add(new ArrayList<>());
        }
        answer = new HashSet<List<Integer>>();
        for (int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());

            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            // 양방향
            graph.get(a).add(b);
            graph.get(b).add(a);
        }

        /*
        1. 플로이드 워셜로 1번부터 나머지 정점까지의 거리를 구한다.
        2. dist 조합으로 겹치지 않는 것들을 모두 탐색한다
        3. 겹치면 제외
        */
        dist = new int[N+1];
        Arrays.fill(dist,-1);

        bfs(1);

        int[] countByDist = new int[N];

        for (int i=1; i<=N; i++) {
            countByDist[dist[i]]++;
        }

        long answer = 1;
        for (int count : countByDist) {
            if (count > 0) {
                answer = (answer * (count+1)) % MOD;
            }
        }

        answer = (answer -1 + MOD) % MOD;
        System.out.println(answer);
    }
    public static void bfs(int start) {
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(start);
        dist[start] = 0;

        while (!q.isEmpty()) {
            int curr = q.poll();
            for (int next : graph.get(curr)) {
                if (dist[next] == -1) {
                    dist[next] = dist[curr] + 1;
                    q.offer(next);
                }
            }
        }
    }
}