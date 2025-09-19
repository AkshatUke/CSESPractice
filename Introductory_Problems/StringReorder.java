import java.util.*;
import java.io.*;

public class StringReorder {
    public static boolean checkPossible(int freq[]) {
        int max = 0;
        int total = 0;
        for(int x : freq) {
            max = Math.max(max, x);
            total += x;
        }
        if(max > (total+1)/2) {
            return false;
        }
        return true;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        int freq[] = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'A']++;
        }
        StringBuilder ans = new StringBuilder();
        // for each character in s create _ _ _ _ _ fill each space one by one 
        // Where we want to keep the smallest available character first
        // After adding the smallest character check we can still form the string or not and the previous character must be different
        // if ok add character to ans
        // If not break and give ans -1
        for(int i = 0;i < s.length();i++) {
            boolean changed = false;
            for(int j = 0;j < 26;j++) {
                if(freq[j] == 0) {
                    continue;
                }
                freq[j]--;
                if(checkPossible(freq) && ((ans.length() == 0) || (ans.charAt(i-1) != ((char)(j+'A'))))) {
                    ans.append(((char)(j+'A')));
                    changed = true;
                    break;
                }
                else {
                    freq[j]++;
                }
            }
            if(!changed) {
                ans = new StringBuilder();
                ans.append(-1);
                break;
            }
        }
        System.out.println(ans);
    }
}
