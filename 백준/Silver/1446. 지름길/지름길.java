import java.io.*;
import java.util.*;


class Edge{
    int num;
    int value;

    public Edge(int num, int value) {
        this.num = num;
        this.value = value;
    }
}
public class Main {

    static List<List<Edge>> graph;
    static int D;
    static int answer;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        // 지름길의 개수
        int N = Integer.parseInt(st.nextToken());

        // 고속도르의 길이 D
        D = Integer.parseInt(st.nextToken());

        graph = new ArrayList<>();
        answer = Integer.MAX_VALUE;
        for (int i=0; i<10000; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());
            int start = Integer.parseInt(st.nextToken());
            int end = Integer.parseInt(st.nextToken());
            int dist = Integer.parseInt(st.nextToken());

            graph.get(start).add(new Edge(end, dist));
        }
        dfs(0,0);


        System.out.println(answer);
    }
    public static void dfs(int now, int value) {
        if (now > D) return;
        if(now == D) {
            answer = Math.min(answer, value);
            return;
        }
        if(!graph.get(now).isEmpty()) {
            for (Edge e : graph.get(now)) {
                dfs(e.num, value + e.value);
            }
        }

        dfs(now+1,value+1);

    }
}