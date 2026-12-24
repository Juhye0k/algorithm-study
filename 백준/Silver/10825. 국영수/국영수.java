
import java.io.*;
import java.util.*;



class Node implements Comparable<Node>{
    @Override
    public int compareTo(Node o) {
        if (this.korean == o.korean) {
            if (this.english == o.english) {
                if(this.math == o.math) {
                    return this.name.compareTo(o.name);
                }
                return o.math - this.math;
            }
            return this.english - o.english;
        }
        return o.korean - this.korean;
    }

    String name;
    int korean;
    int english;
    int math;
    public Node(String name, int korean, int english, int math) {
        this.name = name;
        this.korean = korean;
        this.english = english;
        this.math = math;
    }
}
public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


        int N = Integer.parseInt(br.readLine());
        List<Node> list = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            String name = st.nextToken();

            int korean = Integer.parseInt(st.nextToken());
            int english = Integer.parseInt(st.nextToken());
            int math = Integer.parseInt(st.nextToken());

            list.add(new Node(name, korean, english, math));

        }
        Collections.sort(list);
        StringBuilder sb = new StringBuilder();

        for (int i=0; i<N; i++) {
            sb.append(list.get(i).name).append("\n");
        }
        System.out.println(sb);

    }

}