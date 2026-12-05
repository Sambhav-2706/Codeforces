import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int q = sc.nextInt();
        String s = sc.next();
        String t = sc.next();
        int[] pref = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            pref[i] = pref[i - 1];
            if (i + m - 1 <= n && s.startsWith(t, i - 1)) {
                pref[i]++;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < q; i++) {
            int l = sc.nextInt();
            int r = sc.nextInt();
            int max = r - m + 1;
            if (max < l) {
                sb.append(0).append('
');
            } else {
                sb.append(pref[max] - pref[l - 1]).append('
');
            }
        }
        System.out.print(sb);
    }
}