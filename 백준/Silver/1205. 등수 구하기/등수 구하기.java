import java.io.*;
import java.util.*;



public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int newScore = Integer.parseInt(st.nextToken());
        int P = Integer.parseInt(st.nextToken());
        List<Integer> ar = new ArrayList<>();
        if (N == 0)  {
            System.out.println(1);
            return;
        }
        st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            ar.add(Integer.parseInt(st.nextToken()));
        }
        if (N==P && newScore <= ar.get(N-1)) {
            System.out.println(-1);
            return;
        }
        int rank = 1;

        for (int i=0; i<N; i++) {
            if (ar.get(i) > newScore) {
                rank++;
            }
            else {
                break;
            }
        }

        System.out.println(rank);

    }

}