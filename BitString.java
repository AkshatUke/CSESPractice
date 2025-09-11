import java.util.*;
public class BitString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextInt();
        long ans = 1;
        long mod = 1000000007;
        for(long i = n;i >= 1;i--) {
            ans = (ans * 2)%mod;
        }
        System.out.println(ans);
    }
}
