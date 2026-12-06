import java.io.*;
import java.util.*;

public class Main {
    static boolean[][] visited;
    static int[] dx = {1,0,-1,0};
    static int[] dy = {0,1,0,-1};
    static int n,m;
    static int[][] ar;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        
        if (n==1) {
            System.out.println(1);
            return;
        }
        
        int prev2 = 1;
        int prev1 = 2;
        
        for (int i = 3; i <= n; i++) {
            int cur = (prev1 + prev2) %10;
            prev2 = prev1;
            prev1 = cur;
        }
        System.out.println(prev1);
    }
}