

import org.w3c.dom.Node;

import java.io.*;
import java.util.*;

class Edge {
    int num;
    int value;

    public Edge(int num, int value) {
        this.num = num;
        this.value = value;
    }
}




public class Main {

    static int N,M;
    static List<List<Edge>> graph = new ArrayList<>();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));



        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());


        for (int i=0; i<=N; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());

            int start = Integer.parseInt(st.nextToken());
            int end = Integer.parseInt(st.nextToken());
            int value = Integer.parseInt(st.nextToken());

            graph.get(start).add(new Edge(end, value));
            graph.get(end).add(new Edge(start, value));
        }
        int[] result = dijkstra(1);

        System.out.println(result[N]);







    }
    public static int[] dijkstra(int start) {
        PriorityQueue<Edge> pq = new PriorityQueue<>((a, b) -> a.value - b.value);
        pq.add(new Edge(start, 0));

        int[] dist = new int[N+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[1] = 0;
        while (!pq.isEmpty()) {
            Edge cur = pq.poll();

            for (Edge next : graph.get(cur.num)) {
                if (next.value > dist[next.num]) continue;

                if (dist[cur.num] + next.value < dist[next.num]) {
                    dist[next.num] = dist[cur.num] + next.value;
                    pq.add(new Edge(next.num, dist[next.num]));
                }
            }
        }
        return dist;
    }

}