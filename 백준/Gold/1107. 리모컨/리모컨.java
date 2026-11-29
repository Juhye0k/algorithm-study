import java.io.*;
import java.util.*;





public class Main {


    static int[][] ar;
    static int n;
    static int answer;
    static int size;
    static boolean[] can;
    public static void main(String[] args) throws IOException {
        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        size = str.length();
        n = Integer.parseInt(str);
        if (n == 100) {
            System.out.println(0);
            return;
        }
        int m = Integer.parseInt(br.readLine());
        can = new boolean[10];
        if(m!=0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i=0; i<m; i++) {
                int num = Integer.parseInt(st.nextToken());
                can[num] = true;
            }
        }

        answer = Math.abs(n-100);
        /*
         가장 가까운 수를 일단 클릭 ->  + - 로 계산

         가장 가까운 수를 어떻게 찾지?
         */
        if (!can[0]) {
            answer = Math.min(answer, 1 + n);
        }
        dfs(0,0);
        System.out.println(answer);
    }
    public static void dfs(int num, int length) {
        if (length >0) {
            int press = length + Math.abs(n-num);
            answer = Math.min(answer, press);
        }
        if(length == 6) {
            return;
        }

        for (int i=0; i<10; i++) {
            if(length == 0 && i==0) continue;
            if(can[i]) continue;
            dfs(num*10+i, length+1);
        }


    }

}