import java.io.*;
import java.util.*;





public class Main {


    static int N;
    static boolean[] visited;
    static List<Integer> list = new ArrayList<>();
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws IOException {
        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        visited = new boolean[N+1];

        dfs(0);
        System.out.println(sb);
    }
    public static void dfs(int length) {

        if (length == N) {
            for(int i=0; i<N; i++) {
                sb.append(list.get(i)).append(" ");
            }
            sb.append("\n");
            return;
        }
        for (int i=1; i<=N; i++) {
            if(!visited[i]) {
                visited[i] = true;
                list.add(i);
                dfs(length+1);
                visited[i] = false;
                list.remove(list.size()-1);
            }
        }
    }

}