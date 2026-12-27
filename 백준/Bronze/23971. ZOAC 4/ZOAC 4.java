

import org.w3c.dom.Node;

import java.io.*;
import java.util.*;






public class Main {




    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int H = Integer.parseInt(st.nextToken());
        int W = Integer.parseInt(st.nextToken());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());


        int width = 0;
        for (int i=0; i<H; i+=N+1) {
            width +=1;
        }
        int height = 0;
        for (int i=0; i<W; i+=M+1) {
            height +=1;
        }
        System.out.println(width*height);





    }

}