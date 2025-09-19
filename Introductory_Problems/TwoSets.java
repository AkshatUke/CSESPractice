import java.util.*;
public class TwoSets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long total = (n*(n+1))/2;
        if(total % 2 != 0) {
            System.out.println("NO");
        }
        else {
            // I will first start with largest element in array or the seq then start adding it to set1 until the largest is greater than required then directly add remainging part to set1
            // ex 7
            // half of total sum will be 14
            // add 7 set1 now largest is 6
            // we require 7 to make set1 == 14 here 6 <= 7 so add 6 to the set1 
            // after adding 6 to set1 sum become 13
            // now the required becomes 1 to make set1 14 and largest is 5 
            // 1 2 3 4 5 are not used and we need 1 for making set1 14 so we can directly add the remaining to the set1
            // final the set1 becomes {7 6 1}  
            // And other remaining to the set2 making set2 {2 3 4 5}
            HashSet<Long> picked = new HashSet<>();
            long set1 = 0;
            long half = total/2;
            long i = n;
            while(half - set1 >= i) {
                picked.add(i);
                set1 += i;
                i--;
            }
            if(half - set1 != 0) {
                picked.add(half - set1);
            }
            StringBuilder ans = new StringBuilder();
            ans.append("YES\n");
            ans.append(picked.size()+"\n");
            for(long x : picked) {
                ans.append(x+" ");
            }
            ans.append("\n");
            ans.append(n - picked.size()+"\n");
            for(int j = 1;j <= n;j++) {
                if(!picked.contains((long)j)) {
                    ans.append(j+" ");
                }
            }
            System.out.println(ans);
        }
    }
}
