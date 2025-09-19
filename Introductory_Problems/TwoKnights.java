import java.util.*;
public class TwoKnights {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        StringBuilder ans = new StringBuilder();
        ans.append("0\n");
        for(long i = 2;i <= n;i++) {
            long totalWays = (i*i)*((i*i)-1)/2; // Total Number of ways where 2 knights can be placed with no restrictions
            long invalidWays = 4 * (i-1) * (i-2); // Here the invalidWays are calculated in 2 X 3 there are 2 invalid ways in 3 X 2 there are 2 invalid way so how may 2 X 3 and 3 X 2 matrix is present that are invalid 
            long x = totalWays - invalidWays; 
            ans.append(x+"\n");
        }
        System.out.println(ans);
    }
}
