import java.util.*;
import java.io.*;
public class GridPathDescription {
    static int[][] dir;
    static String moves;
    static int ans = 0;
    static int n;
    public static void path(String s, int curr, int r, int c, boolean vis[][]) {
        if((r-1 >= 0 && r+1 < n && c-1 >= 0 && c+1 < n) && (vis[r-1][c] && vis[r+1][c]) && (!vis[r][c-1] && !vis[r][c+1])) {
            return;
        }
        if((r-1 >= 0 && r+1 < n && c-1 >= 0 && c+1 < n) && (!vis[r-1][c] && !vis[r+1][c]) && (vis[r][c-1] && vis[r][c+1])) {
            return;
        }
        if(r == n-1 && c == 0) {
            for(int i = 0;i < n;i++) {
                for(int j = 0;j < n;j++) {
                    if(!vis[i][j]) {
                        return;
                    }
                }
            }
            ans++;
            return;
        }
        for(int i = 0;i < 4;i++) {
            if(s.charAt(curr) != '?' && s.charAt(curr) != moves.charAt(i)) {
                continue;
            }
            int x[] = dir[i];
            int r1 = r+x[0];
            int c1 = c+x[1];
            if((Math.min(r1, c1) >= 0 && Math.max(r1, c1) < n) && !vis[r1][c1]) {
                vis[r1][c1] = true;
                path(s, curr+1, r1, c1, vis);
                vis[r1][c1] = false;
            }
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        dir = new int[][]{
            {0, -1},
            {0, 1},
            {-1, 0},
            {1, 0}
        };
        moves = "LRUD";
        ans = 0;
        n = 7;
        boolean vis[][] = new boolean[n][n];
        vis[0][0] = true;
        path(s, 0, 0, 0, vis);
        System.out.println(ans);
    }
}
