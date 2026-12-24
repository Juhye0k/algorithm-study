
import org.w3c.dom.Node;

import java.io.*;
import java.util.*;



public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());

        String d = st.nextToken();

        int answer = 0;
        for (int i=1; i<=N; i++) {
            String s = String.valueOf(i);

            if (s.contains(d)) {
                for (int j=0; j<s.length(); j++) {
                    if(s.charAt(j) == d.charAt(0)) {
                        answer++;
                    }
                }
            }
        }

        System.out.println(answer);

    }

}