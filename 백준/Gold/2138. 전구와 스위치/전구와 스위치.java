import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    static int N;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        char[] start = br.readLine().toCharArray();
        char[] end = br.readLine().toCharArray();

        int withFirst = calculate(start, end, true);
        int withoutFirst = calculate(start, end, false);

        if (withFirst == -1) {
            System.out.println(withoutFirst);
        } else if (withoutFirst == -1) {
            System.out.println(withFirst);
        } else {
            System.out.println(Math.min(withFirst, withoutFirst));
        }
    }

    static int calculate(char[] start, char[] end, boolean pressFirst) {
        char[] str = start.clone();
        int result = 0;

        if (pressFirst) {
            makeChar(str, 0);
            result++;
        }

        for (int i = 1; i < N; i++) {
            if (str[i - 1] != end[i - 1]) {
                makeChar(str, i);
                result++;
            }
        }

        return str[N - 1] == end[N - 1] ? result : -1;
    }

    static void makeChar(char[] str, int index) {
        int left = Math.max(0, index - 1);
        int right = Math.min(N - 1, index + 1);

        for (int i = left; i <= right; i++) {
            str[i] = str[i] == '0' ? '1' : '0';
        }
    }
}