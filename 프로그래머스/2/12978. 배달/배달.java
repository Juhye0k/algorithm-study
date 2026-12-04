import java.util.*;

class Edge {
    int num;
    int value;
    
    public Edge (int num, int value) {
        this.num = num;
        this.value = value;
    }
}

class Solution {
    
    static int N;
    static List<List<Edge>> graph;
    public int solution(int N, int[][] road, int K) {
        int answer = 0;
        this.N = N;
        // [실행] 버튼을 누르면 출력 값을 볼 수 있습니다
        
        graph = new ArrayList<>();
        for (int i=0; i<=N; i++) {
            graph.add(new ArrayList<>());
        }
        
        for (int i=0; i<road.length; i++) {
            int a = road[i][0];
            int b = road[i][1];
            int value = road[i][2];
            
            graph.get(a).add(new Edge(b,value));
            graph.get(b).add(new Edge(a,value));
        }
        
        
        int[] dist = dijkstra(1);
        for (int i=1; i<=N; i++) {
            if(dist[i] <= K) answer++;
        }
        
        return answer;
    }
    public static  int[] dijkstra(int start) {
        int[] dist = new int[N+1];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[start] = 0;
        PriorityQueue<Edge> pq = new PriorityQueue<>((a,b) -> a.value-b.value);
        pq.add(new Edge(1,0));
        while (!pq.isEmpty()) {
            Edge e = pq.poll();
            for (Edge temp : graph.get(e.num)) {
                
                if (e.value > dist[e.num]) continue;

                if (dist[temp.num] > dist[e.num] + temp.value) {
                    dist[temp.num] = dist[e.num] + temp.value;
                    pq.add(new Edge(temp.num, dist[temp.num]));
                }
            }
            
        }
        return dist;
    }
    
}