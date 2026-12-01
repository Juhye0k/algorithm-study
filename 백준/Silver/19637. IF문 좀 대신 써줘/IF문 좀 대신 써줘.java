
import java.io.*;
import java.util.*;


class Node {
    String name;
    int num;

    public Node(String name, int num) {
        this.name = name;
        this.num = num;
    }
}

public class Main {



    public static void main(String[] args) throws IOException {
        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));


        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        List<Node> list = new ArrayList<>();


        for (int i=0; i<N; i++) {
            st = new StringTokenizer(br.readLine());

            String s = st.nextToken();
            int num = Integer.parseInt(st.nextToken());

            list.add(new Node(s, num));
        }
        StringBuilder sb = new StringBuilder();
        for (int i=0; i<M; i++) {
            int power = Integer.parseInt(br.readLine());
            sb.append(check(power, list)).append("\n");
        }
        System.out.println(sb);
    }
    public static String check(int power, List<Node> list) {
        int left = 0;
        int right = list.size()-1;

        while(left <= right) {
            int mid = (left+right)/2;
            if(list.get(mid).num>=power) {
                right = mid-1;
            }
            else {
                left = mid+1;
            }
        }
        return list.get(left).name;
    }
}