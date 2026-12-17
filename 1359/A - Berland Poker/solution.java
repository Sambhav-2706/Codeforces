import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int k = sc.nextInt();
            int cpp = n / k;
            int x = Math.min(m, cpp);
            int rj = m - x;
            int op = k - 1;
            int y = (rj + op - 1) / op;
            System.out.println(x - y);
        }
    }
}