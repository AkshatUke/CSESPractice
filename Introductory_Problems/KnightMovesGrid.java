import java.util.*;
class Pair {
    int a;
    int b;
    Pair(int a, int b) {
        this.a = a;
        this.b = b;
    }
}
public class KnightMovesGrid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int mat[][] = new int[n][n];
        int op[][] = {
            {-2, -1},
            {-2, 1},
            {-1, -2},
            {-1, 2},
            {1, -2},
            {1, 2},
            {2, -1},
            {2, 1}
        };
        for(int x[] : mat) {
            Arrays.fill(x, -1);
        }
        Queue<Pair> q = new LinkedList<>();
        mat[0][0] = 0;
        q.add(new Pair(0, 0));
        q.add(null);
        int curr = 1;
        while(!q.isEmpty()) {
            Pair c = q.remove();
            if(c == null) {
                if(q.isEmpty()) {
                    break;
                }
                c = q.remove();
                q.add(null);
                curr++;
            }
            for(int i = 0;i < 8;i++) {
                int a = c.a + op[i][0];
                int b = c.b + op[i][1];
                if(a < 0 || a >= n || b < 0 || b >= n) {
                    continue;
                }
                if(mat[a][b] != -1) {
                    continue;
                }
                mat[a][b] = curr;
                q.add(new Pair(a, b));
            }
        }
        StringBuilder ans = new StringBuilder();
        for(int x[] : mat) {
            for(int y : x) {
                ans.append(y+" ");
            }
            ans.append("\n");
        }
        System.out.println(ans);
    }
}
