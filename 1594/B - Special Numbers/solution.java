import java.util.*;
public class Main {
    private static final long MOD = 1_000_000_007L;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            long n = sc.nextLong();
            long k = sc.nextLong();
            long ans = 0;
            long power = 1; 
            while (k > 0) {
                if ((k & 1L) == 1L) {
                    ans = (ans + power) % MOD;
                }
                power = (power * n) % MOD;
                k >>= 1;
            }
            sb.append(ans).append('
');
        }
        System.out.print(sb);
    }
}