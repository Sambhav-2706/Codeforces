import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] dp = new int[100001];
        int[] p = new int[10];
        int ans = 1;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (x == 1) continue;
            int count = 0, best = 0;
            for (int d = 2; d * d <= x; d++) {
                if (x % d == 0) {
                    p[count++] = d;
                    best = Math.max(best, dp[d]);
                    while (x % d == 0) x /= d;
                }
            }
            if (x > 1) {
                p[count++] = x;
                best = Math.max(best, dp[x]);
            }
            int cur = best + 1;
            for (int j = 0; j < count; j++) dp[p[j]] = cur;
            if (cur > ans) ans = cur;
        }
        System.out.println(ans);
    }
}