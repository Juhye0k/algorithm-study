import java.io.*;
import java.util.*;



public class Main {

    static int[] ar;
    static int N;
    static int answer;
    static boolean[] visited;
    static List<Integer> answerList = new ArrayList<>();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        answer = 0;
        ar = new int[N+1];
        for (int i=1; i<=N; i++) {
            ar[i] = Integer.parseInt(br.readLine());
        }

        for (int i=1; i<=N; i++) {
            visited = new boolean[N+1];
            visited[i] = true;
            dfs(i,i);
        }

        Collections.sort(answerList);
        StringBuilder sb = new StringBuilder();
        sb.append(answerList.size()).append("\n");
        for (int num : answerList) {
            sb.append(num).append("\n");
        }
        System.out.print(sb);
    }
    public static void dfs(int current, int start) {
        int next = ar[current];

        if (next == start) {
            answerList.add(start);
            return;
        }
        if(!visited[next]) {
            visited[next] = true;
            dfs(next, start);
        }
    }
}