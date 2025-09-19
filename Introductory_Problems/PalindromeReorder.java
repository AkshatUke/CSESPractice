import java.util.*;

public class PalindromeReorder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int cnt[] = new int[26];
        for (int i = 0; i < s.length(); i++) {
            cnt[s.charAt(i) - 'A']++;
        }
        int odd = -1;
        for (int i = 0; i < 26; i++) {
            if (cnt[i] % 2 != 0) {
                if (odd == -1) {
                    odd = i;
                } else {
                    System.out.println("NO SOLUTION");
                    return;
                }
            }
        }
        StringBuilder ans = new StringBuilder();
        for(int i = 0;i < 26;i++) {
            int x = cnt[i]/2;
            cnt[i] = x;
            while(x > 0) {
                char c = (char)('A'+i);
                ans.append(c);
                x--;
            }
            if(i == odd) {
                cnt[i]++;
            }
        }
        if(odd != -1) {
            char c = (char)('A'+odd);
            ans.append(c);
            cnt[odd]--;
        }
        for(int i = 25;i >= 0;i--) {
            int x = cnt[i];
            while(x > 0) {
                char c = (char)('A'+i);
                ans.append(c);
                x--;
            }
        }
        System.out.println(ans);
    }
}
