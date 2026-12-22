
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;


public class Main {
    static int[][] ar;
    static boolean[][] row = new boolean[9][10];
    static boolean[][] col = new boolean[9][10];
    static boolean[][] box = new boolean[9][10];
    static List<int[]> blanks = new ArrayList<>();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        ar = new int[9][9];



        for (int i=0; i<9; i++) {
            String s = br.readLine();
            for (int j=0; j<9; j++) {
                int num = s.charAt(j) - '0';
                ar[i][j] = num;
                if (num == 0) {
                    blanks.add(new int[]{i,j});
                }else {
                    row[i][num] = true;
                    col[j][num] = true;
                    box[i/3*3+j/3][num] = true;
                }
            }
        }
        dfs(0);
    }
    public static void dfs(int num) {


        if (num == blanks.size() ) {
            StringBuilder sb = new StringBuilder();
            for (int i=0; i<9; i++) {
                for (int j=0; j<9; j++) {
                    sb.append(ar[i][j]);
                }
                sb.append("\n");
            }
            System.out.println(sb);
            System.exit(0);
        }
        int x = blanks.get(num)[0];
        int y = blanks.get(num)[1];
        int b = x/3*3+y/3;

        for (int i=1; i<=9; i++) {
            if (row[x][i] || col[y][i] || box[b][i]) continue;

            ar[x][y] = i;
            row[x][i] = col[y][i] = box[b][i] = true;
            dfs(num+1);
            row[x][i] = col[y][i] = box[b][i] = false;
        }

    }
}