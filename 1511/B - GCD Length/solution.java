import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            int g = 1;
            for (int i = 1; i < c; i++) g *= 10;
            int x = g;
            while (String.valueOf(x).length() < a) x *= 2;
            int y = g;
            while (String.valueOf(y).length() < b) y *= 3;
            System.out.println(x + " " + y);
        }
    }
}