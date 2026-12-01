import java.io.*;
import java.util.*;




public class Main {



    public static void main(String[] args) throws IOException {
        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));



        int N = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] ar = new int[N+1];
        int[] count = new int[N+1];
        int[] nearest = new int[N+1];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i=1; i<=N; i++) {
            ar[i] = Integer.parseInt(st.nextToken());
        }
        List<List<Integer>> list = new ArrayList<>();
        for (int i=0; i<N; i++) {
            list.add(new ArrayList<>());
        }
        // 오른쪽 사이클
        for (int i=1; i<=N; i++) {

            // 현재 숫자가 스택에 있는 숫자보다 크거나 같다
            while (!stack.isEmpty() && ar[stack.peek()]<= ar[i]) {
                stack.pop();
            }

            count[i] = stack.size();
            if (!stack.isEmpty()) {
                nearest[i] = stack.peek();
            }
            stack.push(i);
        }
        stack.clear();

        for (int i=N; i>=1; i--) {
            while (!stack.isEmpty() && ar[stack.peek()]<= ar[i]) {
                stack.pop();
            }

            count[i] += stack.size();

            if(!stack.isEmpty()) {
                int right = stack.peek();

                if (nearest[i] == 0 || right-i < i-nearest[i]) {
                    nearest[i] = right;
                }
            }
            stack.push(i);
        }
        StringBuilder sb = new StringBuilder();
        for (int i=1; i<=N; i++) {
            sb.append(count[i]);
            if (count[i] >0) {
                sb.append(" ").append(nearest[i]);
            }
            sb.append("\n");
        }
        System.out.println(sb);
    }
}