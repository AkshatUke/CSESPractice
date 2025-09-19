import java.util.*;
import java.io.*;
public class RaabGameI {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        int arr[][] = new int[t][3];
        
        for(int idx = 0;idx < t;idx++) {
            String temp[] = br.readLine().split(" ");
            arr[idx][0] = Integer.parseInt(temp[0]);
            arr[idx][1] = Integer.parseInt(temp[1]);
            arr[idx][2] = Integer.parseInt(temp[2]);
        }
        StringBuilder ans = new StringBuilder();
        for(int idx = 0;idx < t;idx++) {
            // ans.append(idx+" > ");
            int n = arr[idx][0];
            int a = arr[idx][1];
            int b = arr[idx][2];
            StringBuilder temp = new StringBuilder();
            if((a+b) > n) {
                ans.append("NO\n");
            }
            else if((a==0 || b==0) && a!=b) {
                ans.append("NO\n");
            }
            else {
                // ans.append(idx +" > \n");
                temp.append("YES\n");
                int ch[][] = new int[2][n];
                for(int i = 1;i <= n;i++) {
                    ch[0][i-1] = i;
                    temp.append(i+" ");
                }
                temp.append("\n");
                int l = b+1;
                int r = (n-a);
                for(int i = (n-a-1);i >= b;i--) {
                    ch[1][i] = i+1;
                }
                int curr = 1;
                for(int i = (n-a);i < n;i++) {
                    ch[1][i] = curr;
                    curr++;
                    if(curr >= l && curr <= r) {
                        curr = r+1;
                    }
                }
                int i = 0;
                while(i < b && ch[1][i] == 0) {
                    ch[1][i] = curr;
                    curr++;
                    if(curr >= l && curr <= r) {
                        curr = r+1;
                    }
                    i++;
                }
                for(int x : ch[1]) {
                    temp.append(x+" ");
                }
                temp.append("\n");
                // for(int x[] : ch) {
                //     for(int y : x) {
                //         ans.append(y+" ");
                //     }
                //     ans.append("\n");
                // }
                boolean v = true;
                l = 0;
                r = 0;
                for(i = 0;i < n;i++) {
                    if(ch[1][i] < ch[0][i]) {
                        l++;
                    }
                    else if(ch[1][i] > ch[0][i]) {
                        r++;
                    }
                }
                if(a != l || b != r) {
                    v = false;
                }
                if(v) {
                    ans.append(temp.toString());
                }
                else {
                    ans.append("NO\n");
                }
            }
        }
        System.out.println(ans);
    }
}
