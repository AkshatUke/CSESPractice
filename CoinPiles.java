import java.util.*;
import java.io.*;

public class CoinPiles {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        StringBuilder ans = new StringBuilder();
        while (t-- > 0) {
            String inp[] = br.readLine().split(" ");
            long a = Long.parseLong(inp[0]);
            long b = Long.parseLong(inp[1]);
            while (a > 2 && b > 2) {
                if (a % 2L != 0) {
                    a--;
                    b -= 2L;
                }
                if (b % 2L != 0) {
                    b--;
                    a -= 2L;
                }
                a = a / 2L;
                b = b / 2L;
            }
            if ((2L * a == b) || (b * 2L == a)) {
                ans.append("YES\n");
            } else {
                ans.append("NO\n");
            }
        }
        System.out.println(ans);
    }
}
