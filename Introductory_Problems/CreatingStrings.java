import java.util.*;

public class CreatingStrings {
    public static boolean empty(int arr[]) {
        for (int x : arr) {
            if (x != 0) {
                return false;
            }
        }
        return true;
    }

    public static void helper(StringBuilder cs, StringBuilder ans, HashSet<String> set, int arr[]) {
        if (empty(arr)) {
            if (!set.contains(cs.toString())) {
                set.add(cs.toString());
                ans.append(cs.toString() + "\n");
            }
            return;
        }
        for (int i = 0; i < 26; i++) {
            if (arr[i] >= 1) {
                arr[i]--;
                helper(cs.append((char)(i + 'a')), ans, set, arr);
                cs.deleteCharAt(cs.length() - 1);
                arr[i]++;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int arr[] = new int[26];
        int n = s.length();
        HashSet<String> set = new HashSet<>();
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < n; i++) {
            arr[s.charAt(i) - 'a']++;
        }
        helper(new StringBuilder(), ans, set, arr);
        System.out.println(set.size());
        System.out.println(ans);
    }
}
