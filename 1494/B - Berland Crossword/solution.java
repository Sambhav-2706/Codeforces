import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = sc.nextInt();
            int u = sc.nextInt();
            int r = sc.nextInt();
            int d = sc.nextInt();
            int l = sc.nextInt();
            int a = u, b = r, x = d, y = l;
            if (u == n) {
                y--; 
                b--; 
            }
            if (d == n) {
                y--; 
                b--; 
            }
            if (l == n) {
                a--; 
                x--; 
            }
            if (r == n) {
                a--; 
                x--; 
            }
            if (u == n - 1) {
                if (y > b) y--;
                else b--;
            }
            if (d == n - 1) {
                if (y > b) y--;
                else b--;
            }
            if (l == n - 1) {
                if (a > x) a--;
                else x--;
            }
            if (r == n - 1) {
                if (a > x) a--;
                else x--;
            }
            if (a >= 0 && b >= 0 && x >= 0 && y >= 0) {
                sb.append("YES
");
            } else {
                sb.append("NO
");
            }
        }
        System.out.print(sb.toString());
    }
}