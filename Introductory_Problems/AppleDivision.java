import java.util.*;
public class AppleDivision {
    static long ans;
    public static void helper(int curr, long t, int arr[], long sum) {
        if(curr >= arr.length) {
            return;
        }
        if(sum >= t) {
            ans = Math.min(ans, sum);
            return;
        }
        helper(curr+1, t, arr, sum+arr[curr]);
        helper(curr+1, t, arr, sum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        ans = Long.MAX_VALUE;
        long total = 0;
        for(int i = 0;i < n;i++) {
            arr[i] = sc.nextInt();
            total += arr[i];
        }
        helper(0, (total/2L), arr, 0);
        if(ans == Long.MAX_VALUE) {
            ans = 0;
        }
        System.out.println(Math.abs(total-ans-ans));
    }
}
