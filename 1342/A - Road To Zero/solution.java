import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long x = sc.nextLong();
            long y = sc.nextLong();
            long a = sc.nextLong();
            long b = sc.nextLong();
            long min = Math.min(x, y);
            long dif = Math.abs(x - y);
            long dual = Math.min(b, 2 * a);
            long total = (min * dual) + (dif * a);
            System.out.println(total);
        }
    }
}