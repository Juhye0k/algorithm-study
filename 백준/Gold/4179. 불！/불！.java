
import java.io.*;
import java.util.*;



public class Main {


    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};
    static int R,C;
    static final int INF = 1_000_000_000;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


        StringTokenizer st = new StringTokenizer(br.readLine());

        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());

        char[][] map = new char[R][C];
        int[][] fireDist = new int[R][C];
        int[][] jihoonDist = new int[R][C];

        ArrayDeque<int[]> fireQueue = new ArrayDeque<>();
        ArrayDeque<int[]> jihoonQueue = new ArrayDeque<>();

        for (int i = 0; i < R; i++) {
            String s = br.readLine();
            Arrays.fill(fireDist[i], INF);
            Arrays.fill(jihoonDist[i], -1);

            for (int j = 0; j < C; j++) {
                char ch = s.charAt(j);
                map[i][j] = ch;
                if(ch == 'J') {
                    jihoonQueue.add(new int[]{i,j});
                    jihoonDist[i][j] = 0;
                }
                else if(ch == 'F') {
                    fireQueue.add(new int[]{i,j});
                    fireDist[i][j] = 0;
                }
            }
        }

        while (!fireQueue.isEmpty()) {
            int[] cur = fireQueue.poll();

            int r = cur[0], c = cur[1];

            for (int d=0; d<4; d++) {
                int nr = r + dx[d];
                int nc = c + dy[d];

                if (!isGrid(nr, nc)) continue;
                if (map[nr][nc] == '#' || fireDist[nr][nc] != INF) continue;

                fireDist[nr][nc] = fireDist[r][c] + 1;
                fireQueue.add(new int[]{nr,nc});
            }
        }

        while (!jihoonQueue.isEmpty()) {
            int[] cur = jihoonQueue.poll();

            int r = cur[0], c = cur[1];
            int nextTime = jihoonDist[r][c] + 1;

            for (int d=0; d<4; d++) {
                int nr = r + dx[d];
                int nc = c + dy[d];

                if (!isGrid(nr, nc))  {
                    System.out.println(nextTime);
                    return;
                }
                if (map[nr][nc] == '#' || jihoonDist[nr][nc] != -1) continue;
                if (nextTime >= fireDist[nr][nc]) continue;

                jihoonDist[nr][nc] = nextTime;
                jihoonQueue.add(new int[]{nr,nc});
            }
        }



        System.out.println("IMPOSSIBLE");

    }
    
    

    public static boolean isGrid(int x, int y) {
        return x>=0 && x<R && y>=0 && y<C;
    }

    public static boolean isPossible(int x, int y) {
        return x==0 || y==0 || x==R-1 || y==C-1;
    }
}