import java.util.*;
public class MexGridConstruction {
    public static boolean smallest(int mat[][], int r, int c, int k) {
        for(int i = 0;i < mat.length;i++) {
            if(mat[i][c] == k) {
                return false;
            }
        }
        for(int i = 0;i < mat[0].length;i++) {
            if(mat[r][i] == k) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int mat[][] = new int[n][n];
        for(int i = 0;i < n-1;i++) {
            for(int j = i+1;j < n;j++) {
                int k = 1;
                while(!smallest(mat, i, j, k)) {
                    k++;
                }
                mat[i][j] = k;
                mat[j][i] = k;
            }
        }
        for(int x[] : mat) {
            for(int y : x) {
                System.out.print(y+" ");
            }
            System.out.println();
        }
    }
}
