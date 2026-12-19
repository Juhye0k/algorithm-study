
import java.io.*;
import java.util.*;



public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


        StringTokenizer st = new StringTokenizer(br.readLine());

        int M = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());

        int[][] universes = new int[M][N];

        for (int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());
            int[] arr = new int[N];
            int[] sorted = new int[N];

            for (int j=0; j<N; j++) {
                arr[j] = Integer.parseInt(st.nextToken());
                sorted[j] = arr[j];
            }

            Arrays.sort(sorted);

            Map<Integer, Integer> rankMap = new HashMap<>();
            int rank = 0;
            for (int num : sorted) {
                if (!rankMap.containsKey(num)) {
                    rankMap.put(num, rank++);
                }
            }
            for (int j=0; j<N; j++) {
                universes[i][j] = rankMap.get(arr[j]);
            }
        }

        int count = 0;

        for (int i=0; i<M; i++) {
            for (int j =i+1; j<M; j++) {
                if (Arrays.equals(universes[i], universes[j])) {
                    count++;
                }
            }
        }
        System.out.println(count);
    }




}