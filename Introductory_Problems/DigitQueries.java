import java.util.*;
import java.io.*;
public class DigitQueries {
    public static void main(String[] args) throws IOException {
        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
        int q = Integer.parseInt(br.readLine());
        long arr[] = new long[q];
        for(int i = 0;i < q;i++) {
            arr[i] = Long.parseLong(br.readLine());
        }
        StringBuilder ans = new StringBuilder();
        for(int i = 0;i < q;i++) {
            int j = 0;
            long x = 0;
            while((x+((9*(long)(Math.pow(10, j)))*(j+1))) < arr[i]) {
                x += ((9*(long)(Math.pow(10, j)))*(j+1));
                j++;
            }
            long y = (long)Math.pow(10, j)-1;
            // System.out.println(x+" -- "+y);
            long cnt = (arr[i]-x)/(j+1);
            while((cnt*(j+1))+x >= arr[i]) {
                cnt--;
            }
            x += cnt*(j+1);
            cnt++;
            String s = Long.toString(y+cnt);
            // System.out.println(s+" "+x);
            ans.append(s.charAt((int)(arr[i]-x-1))+"\n");
        }
        System.out.println(ans);
    }
}
