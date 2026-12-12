import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        long reqB = 0L;
        long reqS = 0L;
        long reqC = 0L;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'B') {
                reqB++;
            } 
            else if (ch == 'S') {
                reqS++;
            } 
            else if (ch == 'C') {
                reqC++;
            }
        }
        long nb = sc.nextLong();
        long ns = sc.nextLong();
        long nc = sc.nextLong();
        long pb = sc.nextLong();
        long ps = sc.nextLong();
        long pc = sc.nextLong();
        long r = sc.nextLong();
 
        long low = 0;
        long high = 1_000_000_000_000L + 100L;
        long ans = 0;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            long buyB = Math.max(0L, mid * reqB - nb);
            long buyS = Math.max(0L, mid * reqS - ns);
            long buyC = Math.max(0L, mid * reqC - nc);
            long total = buyB * pb + buyS * ps + buyC * pc;
 
            if (total <= r) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println(ans);
    }
}