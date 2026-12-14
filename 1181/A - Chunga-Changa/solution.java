import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long x = sc.nextLong();
        long y = sc.nextLong();
        long z = sc.nextLong();
        long total = (x + y) / z;
        long a = x % z;
        long b = y % z;
        long min = 0;
        if (a + b >= z) {
            min = Math.min(z - a, z - b);
        }
        System.out.println(total + " " + min);
    }
}