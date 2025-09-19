import java.util.*;
import java.io.*;

public class GridColoringI {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String nm[] = br.readLine().split(" ");
        int n = Integer.parseInt(nm[0]);
        int m = Integer.parseInt(nm[1]);
        String arr[] = new String[n];
        for (int i = 0; i < n; i++) {
            arr[i] = br.readLine();
        }
        StringBuilder p = new StringBuilder();
        int temp = arr[0].charAt(0) - 'A';
        temp++;
        int cnt = 1;
        p.append(((char) (temp + 'A')));
        for (int i = 1; i < m; i++) {
            int curr = arr[0].charAt(i) - 'A';
            int x = 0;
            for (int j = 0; j < 4; j++) {
                if (j != temp && j != curr) {
                    x = j;
                    break;
                }
            }
            temp = x;
            cnt++;
            p.append(((char) (x + 'A')));
        }
        arr[0] = p.toString();
        p.append("\n");
        temp = arr[0].charAt(0) - 'A';
        StringBuilder t = new StringBuilder();
        for (int i = 1; i < n; i++) {
            temp = arr[i-1].charAt(0)-'A';
            int curr = arr[i].charAt(0) - 'A';
            int x = 0;
            for (int j = 0; j < 4; j++) {
                if (j != temp && j != curr) {
                    x = j;
                    break;
                }
            }
            temp = x;
            cnt++;
            t.append(((char) (x + 'A')));
            p.append(((char) (x + 'A')));
            for (int j = 1; j < m; j++) {
                curr = arr[i].charAt(j) - 'A';
                int above = arr[i - 1].charAt(j) - 'A';
                x = 0;
                for (int k = 0; k < 4; k++) {
                    if (k != temp && k != curr && k != above) {
                        x = k;
                        break;
                    }
                }
                temp = x;
                cnt++;
                t.append(((char) (x + 'A')));
                p.append(((char) (x + 'A')));
            }
            p.append("\n");
            arr[i] = t.toString();
            t = new StringBuilder();
        }
        System.out.println((cnt == n*m) ? p : "IMPOSSIBLE");
        // System.out.println(cnt);
        // for(String x : arr) {
        // System.out.println(x);
        // }
    }
}
