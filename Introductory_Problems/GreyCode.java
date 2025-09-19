import java.util.*;
public class GreyCode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int bits[] = new int[n];
        StringBuilder ans = new StringBuilder();
        for(int i = 0;i < Math.pow(2, n);i++) {
            int x = i;
            int j = 0;
            while(x > 0) {
                bits[j] = x & 1;
                x = x >> 1;
                j++;
            }
            ans.append(bits[n-1]);
            for(j = n-2;j >= 0;j--) {
                x = bits[j] ^ bits[j+1];
                ans.append(x);
            }
            ans.append("\n");
        }
        System.out.println(ans);
    }
}
