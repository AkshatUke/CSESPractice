import java.util.*;
public class TowerOfHanoi {
    public static void towerofHanoi(int n, char src, char dest, char help, StringBuilder ans) {
        if(n == 1) {
            ans.append(src+" "+dest+"\n");
            return;
        }
        // First move the top (n-1) disks to helper (so the biggest one at the bottom is free).
        towerofHanoi(n-1, src, help, dest, ans);
        // Add last largest nth disk to destination
        ans.append(src+" "+dest+"\n");
        // Finally, move the (n-1) disks on top of it againg from helper.
        towerofHanoi(n-1, help, dest, src, ans);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        StringBuilder ans = new StringBuilder();
        towerofHanoi(n, '1', '3', '2', ans);
        int size = ans.toString().split("\n").length;
        System.out.print(size+"\n");
        System.out.println(ans);
    }
}
