import java.io.*;
import java.util.*;
public class NumberSpiral {
    public static void main(String[] args) throws IOException  {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        StringBuilder ans = new StringBuilder();
        while(t-- > 0) {
            String[] parts = br.readLine().split(" ");
            long x = Long.parseLong(parts[0]);
            long y = Long.parseLong(parts[1]);
            if(x < y) {
                if(y % 2 != 0) {
                    ans.append((y*y)-x+1);
                }
                else {
                    ans.append((y-1)*(y-1)+x);
                }
            }
            else {
                if(x % 2 != 0) {
                    ans.append((x-1)*(x-1)+y);
                }
                else {
                    ans.append((x*x)-y+1);
                }
            }
            if(t == 0) {
                break;
            }
            ans.append("\n");
        }
        System.out.println(ans.toString());
    }
}
