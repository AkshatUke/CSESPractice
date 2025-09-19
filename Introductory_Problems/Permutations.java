import java.util.*;
public class Permutations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n == 2 || n == 3) {
            System.out.println("NO SOLUTION");
        }
        else {
            StringBuilder s = new StringBuilder();
            for(int i = n%2!=0 ? n : n-1;i >= 1;i-=2) {
                s.append(i);
                s.append(" ");
            }
            for(int i = n%2==0? n : n-1;i >= 1;i-=2) {
                s.append(i);
                s.append(" ");
            }
            System.out.println(s.toString());
        }
    }
}
