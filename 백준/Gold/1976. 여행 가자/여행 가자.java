import java.io.*;
import java.util.*;


public class Main {

    static int[] parent;
    static int[] rank;

    static void union(int x, int y) {
        int r1 = find(x);
        int r2 = find(y);
        if(r1 == r2) return;
        int plus = (rank[r1] == rank[r2]) ? 1 : 0;
        if(rank[r1] < rank[r2]) {
            parent[r1] = r2;
        }
        else {
            parent[r2] = r1;
            rank[r1] += plus;
        }
    }

    static int find(int x) {
        if(parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }

    static int N;
    static List<List<Integer>> graph;
    public static void main(String[] args) throws IOException {
        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());

        int M = Integer.parseInt(br.readLine());
        graph = new ArrayList<>();
        for(int i=0; i<=N; i++) {
            graph.add(new ArrayList<>());
        }
        parent = new int[N+1];
        for (int i=1; i<=N; i++) {
            parent[i] = i;
        }
        rank = new int[N+1];

        for (int i=1; i<=N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j=1; j<=N; j++) {
                int num = Integer.parseInt(st.nextToken());
                if(i==j) continue;
                if(num == 1) {
                    graph.get(i).add(j);
                    union(i, j);
                }
            }
        }

        StringTokenizer st = new StringTokenizer(br.readLine());
        boolean answer = true;
        int[] ar = new int[M];
        for(int i=0; i<M; i++) {
            ar[i] = Integer.parseInt(st.nextToken());
        }
        for (int i=0; i<M-1; i++) {
            int a = ar[i];
            int b = ar[i+1];
            if (find(a) == find(b)) {
                continue;
            }
            answer = false;
            break;
        }
        if(answer) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}