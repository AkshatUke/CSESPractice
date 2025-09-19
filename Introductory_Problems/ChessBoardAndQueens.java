import java.util.*;
import java.io.*;
public class ChessBoardAndQueens {
    public static boolean isSafe(int brd[][], int r, int c) {
        if(brd[r][c] == 2) {
            return false;
        }
        int i = r;
        int j = c;
        while(i >= 0 && j >= 0) {
            if(brd[i][j] == 3) {
                return false;
            }
            i--;
            j--;
        }
        i = r;
        j = c;
        while(i < brd.length && j < brd[0].length) {
            if(brd[i][j] == 3) {
                return false;
            }
            i++;
            j++;
        }
        i = r;
        j = c;
        while(i >= 0 && j < brd[0].length) {
            if(brd[i][j] == 3) {
                return false;
            }
            i--;
            j++;
        }
        i = r;
        j = c;
        while(i < brd.length && j >= 0) {
            if(brd[i][j] == 3) {
                return false;
            }
            i++;
            j--;
        }
        i = r;
        j = c;
        while(i >= 0) {
            if(brd[i][j] == 3) {
                return false;
            }
            i--;
        }
        i = r;
        j = c;
        while(i < brd.length) {
            if(brd[i][j] == 3) {
                return false;
            }
            i++;
        }
        i = r;
        j = c;
        while(j < brd[0].length) {
            if(brd[i][j] == 3) {
                return false;
            }
            j++;
        }
        i = r;
        j = c;
        while(j >= 0) {
            if(brd[i][j] == 3) {
                return false;
            }
            j--;
        }
        return true;
    }
    public static int chessBoardAndQueens(int brd[][], int r) {
        if(r >= 8) {
            return 1;
        }
        int ans = 0;
        // in a row try keeping queens at once in all boxes once and calculate posibilities 
        for(int i = 0;i < 8;i++) {
            if(isSafe(brd, r, i)) {
                brd[r][i] = 3;
                ans += chessBoardAndQueens(brd, r+1);
                brd[r][i] = 1;
            }
        }  
        return ans;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder inp = new StringBuilder();
        for(int i = 0;i < 8;i++) {
            inp.append(br.readLine());
        }
        String b = inp.toString();
        int board[][] = new int[8][8];
        int k = 0;
        for(int i = 0;i < 8;i++) {
            for(int j = 0;j < 8;j++) {
                board[i][j] = b.charAt(k) == '.' ? 1 : 2;
                k++;
            }
        }
        // Each row must have at least one queen
        System.out.println(chessBoardAndQueens(board, 0));
    }
}
