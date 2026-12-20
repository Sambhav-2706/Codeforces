import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long m = sc.nextLong();
        if (m % n != 0) {
            System.out.println(-1);
            return;
        }
        long d = m / n;
        int moves = 0;
        while (d % 2 == 0) {
            d /= 2;
            moves++;
        }
        while (d % 3 == 0) {
            d /= 3;
            moves++;
        }
        if (d == 1) {
            System.out.println(moves);
        } else {
            System.out.println(-1);
        }
    }
}