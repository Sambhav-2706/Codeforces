import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long l = sc.nextLong();
        long r = sc.nextLong();
        System.out.println(help(r) - help(l - 1));
    }
    public static long help(long n) {
        if (n < 10) {
            return n;
        }
        long count = 9 + (n / 10);
        long last = n % 10;
        long first = n;
        while (first >= 10) {
            first /= 10;
        }
        if (last < first) {
            count--;
        }
        return count;
    }
}