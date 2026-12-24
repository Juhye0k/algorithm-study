
import java.io.*;
import java.util.*;


public class Main {

    static boolean[] visited;
    static int L,C;
    static char[] ar;
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        L = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());

        visited = new boolean[C];

        ar = new char[C];
        st= new StringTokenizer(br.readLine());
        for (int i=0; i<C; i++) {
            ar[i] = st.nextToken().charAt(0);
        }

        Arrays.sort(ar);
        dfs(0,0,new ArrayList<>());
        System.out.println(sb);
    }
    public static void dfs(int num, int depth,List<Character> list) {

        if (depth == L) {
            int za = 0;
            int mo = 0;
            for (int i=0; i<depth; i++) {
                char c = list.get(i);
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') 
                    mo++;
                else 
                    za++;
                
            }
            if (za >=2 && mo>=1) {
                for (int i=0; i<L; i++) {
                    sb.append(list.get(i));
                }
                sb.append("\n");
            }
           
            return;
        }
        for (int i=num; i<C; i++) {
            if(!visited[i]) {
                visited[i] = true;
                list.add(ar[i]);
                dfs(i,depth+1,list);
                list.remove(list.size()-1);
                visited[i] = false;
            }
        }
    }
}