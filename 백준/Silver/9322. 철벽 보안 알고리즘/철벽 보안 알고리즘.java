
import java.io.*;
import java.util.*;


public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        Map<String, Integer> map1 = new HashMap<>();
        Map<Integer, Integer> map2 = new HashMap<>();
        StringBuilder sb = new StringBuilder();

        for (int i=0; i<T; i++) {
            int n = Integer.parseInt(br.readLine());
            String[] map = new String[n];

            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j=0; j<n; j++) {
                String name = st.nextToken();
                map1.put(name,j);
            }
            st=new StringTokenizer(br.readLine());
            for (int j=0; j<n; j++) {
                String name = st.nextToken();
                int num = map1.get(name);
                map2.put(j,num);
            }

            st = new StringTokenizer(br.readLine());
            for (int j=0; j<n; j++) {
                String name = st.nextToken();
                int num = map2.get(j);
                map[num] = name;
            }
            for (int j=0; j<n; j++) {
                sb.append(map[j]).append(" ");
            }
            sb.append("\n");




        }
        System.out.println(sb);
    }
}