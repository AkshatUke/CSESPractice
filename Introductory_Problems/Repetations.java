import java.util.*;
public class Repetations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        s += '.';
        int ans = 0;
        int cnt = 1;
        for(int i = 1;i < s.length();i++) {
            if(s.charAt(i) == s.charAt(i-1)) {
                cnt++;
            }
            else {
                ans = Math.max(ans, cnt);
                cnt = 1;
            }
        }
        System.out.println(ans);
    }
}
