
import java.io.*;
import java.util.*;


public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


        Long N = Long.parseLong(br.readLine());
        String num = Long.toString(N,2);
        System.out.println(num);
    }

}