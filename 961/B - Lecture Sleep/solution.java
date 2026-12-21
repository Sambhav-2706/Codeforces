import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int sum = 0;
        int[] missed = new int[n];
        for (int i = 0; i < n; i++) {
            int t = sc.nextInt();
            if (t == 1) {
                sum += a[i];
            } else {
                missed[i] = a[i];
            }
        }
        int cur = 0;
        for (int i = 0; i < k; i++) {
            cur += missed[i];
        }
        int max = cur;
        for (int i = k; i < n; i++) {
            cur += missed[i] - missed[i - k];
            if (cur > max) {
                max = cur;
            }
        }
        System.out.println(sum + max);
    }
}