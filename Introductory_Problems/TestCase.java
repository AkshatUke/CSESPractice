import java.util.*;
import java.io.*;
public class TestCase {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        int x = t;
        boolean arr[] = new boolean[t];
        int i = 0;
        while(x > 0) {
            String curr = br.readLine();
            if(curr.equals("YES")) {
                arr[i] = true;
            }
            else if(curr.equals("NO")) {
                arr[i] = true;
            }
            else {
                continue;
            }
            x--;
            i++;
        }
        i = 0;
        x = t;
        while(x > 0) {
            String curr = br.readLine();
            if(curr.equals("YES")) {
                arr[i] = arr[i] ^ true;
            }
            else if(curr.equals("NO")) {
                arr[i] = arr[i] ^ false;
            }
            else {
                continue;
            }
            x--;
            i++;
        }
        i = 0;
        for(boolean y : arr) {
            if(y) {
                System.out.println(i);
            }
            i++;
        }
    }
}
