
import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;


public class Main {



    public static void main(String[] args) throws IOException {
        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int[] height = new int[1001];

        int first = 1001;
        int last = 0;
        int peak = 0;

        for (int i=0; i<n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int position =  Integer.parseInt(st.nextToken());
            int pillarHeight =  Integer.parseInt(st.nextToken());

            height[position] = pillarHeight;
            first = Math.min(first, position);
            last = Math.max(last, position);

            if (pillarHeight > height[peak]) {
                peak = position;
            }
        }
        int area = height[peak];

        int maxHeight = 0;
        for (int x=first; x<peak; x++) {
            maxHeight = Math.max(maxHeight, height[x]);
            area += maxHeight;
        }
        maxHeight = 0;
        for (int x=last; x>peak; x--) {
            maxHeight = Math.max(maxHeight, height[x]);
            area += maxHeight;
        }
        System.out.println(area);

    }
}