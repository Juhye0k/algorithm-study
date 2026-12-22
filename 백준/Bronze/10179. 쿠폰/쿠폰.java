
import java.io.*;
import java.util.*;



public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int num = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();
        for (int i=0; i<num; i++) {
            double a = Double.parseDouble(br.readLine());
            double discounted = a * 0.8;

            sb.append(String.format("$%.2f\n", discounted));

        }
        System.out.print(sb);
    }
}