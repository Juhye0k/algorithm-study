import java.io.*;
import java.util.*;



public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] ar = new int[N];
        for (int i = 0; i < N; i++) {
            ar[i] = Integer.parseInt(st.nextToken());
        }
        int[] newArr = new int[N];
        for (int i = 0; i < N; i++) {
            int num = i+1;
            int value = ar[i];

            int emptyCount = 0;
            for (int j = 0; j < N; j++) {
                if(newArr[j] ==0) {
                    if(emptyCount == value) {
                        newArr[j] = num;
                        break;
                    }
                    emptyCount++;
                }
            }
          
         
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <N; i++) {
            sb.append(newArr[i]).append(" ");
        }
        System.out.println(sb);


    }

}