
import java.io.*;
import java.util.*;



public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


        StringTokenizer st = new StringTokenizer(br.readLine());

        int H = Integer.parseInt(st.nextToken());
        int W = Integer.parseInt(st.nextToken());
        int[] map = new int[W];

        st = new StringTokenizer(br.readLine());
        for (int i=0; i<W; i++) {
            map[i] = Integer.parseInt(st.nextToken());
        }

        int[] leftMax = new int[W];
        int[] rightMax = new int[W];

        leftMax[0] = map[0];
        for (int i=1; i<W; i++) {
            leftMax[i] = Math.max(leftMax[i-1], map[i]);
        }

        rightMax[W-1] = map[W-1];
        for (int i=W-2; i>=0; i--) {
            rightMax[i] = Math.max(rightMax[i+1], map[i]);
        }

        int result = 0;

        for (int i=1; i<W-1; i++) {
            int water = Math.min(leftMax[i], rightMax[i]) - map[i];
            if (water > 0) {
                result += water;
            }
        }
        System.out.println(result);


    }
}