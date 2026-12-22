
import java.io.*;
import java.util.*;



public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        int[] ar = new int[N];
        for (int i=0; i<N; i++) {
            ar[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(ar);

        for (int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            int start = lowerBound(ar, a);
            int end = upperBound(ar, b);
            sb.append(end-start+1).append("\n");
        }
        System.out.println(sb);
    }
    public static int lowerBound(int[] ar, int target) {
        int left = 0;
        int right = ar.length-1;
        int mid = 0;
        int ans = ar.length;
        while (left<=right) {
            mid = (left+right)/2;
            if (ar[mid] >= target) {
                ans = mid;
                right = mid-1;
            }
            else {
                left = mid+1;
            }
        }
        return ans;
    }
    public static int upperBound(int[] ar, int target) {
        int left = 0;
        int right = ar.length-1;
        int mid = 0;
        int ans = -1;
        while (left<=right) {
            mid = (left+right)/2;
            if (ar[mid] > target) {
                right = mid-1;
            }
            else {
                ans = mid;
                left = mid+1;
            }
        }
        return ans;
    }
}