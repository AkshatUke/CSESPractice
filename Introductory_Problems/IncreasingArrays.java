import java.util.*;
public class IncreasingArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long prev = 0;
        long ans = 0;
        for(int i = 0;i < n;i++) {
            long curr = sc.nextLong();
            if(prev > curr) {
                ans += prev - curr;
                curr = prev;
            }
            prev = curr;
        }
        System.out.println(ans);
    }
}
