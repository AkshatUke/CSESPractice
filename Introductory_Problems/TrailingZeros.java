import java.util.*;

public class TrailingZeros {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        int i = 1;
        long ans = 0;
        long p = (long)Math.pow(5, i);
        while(p <= n) {
            ans += n/p;
            i++;
            p = (long)Math.pow(5, i);
        }
        System.out.println(ans);
        // Using Legendre's formula
        // where we can find exponent of any prime number in any factorial
        // the power of a prime p in n is sum of n/(p^1) + n/(p^2) + n/(p^3) ....
        // continue this until (p^x) is not greater than n
    }
}