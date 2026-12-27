import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ones = 0;
        int cur = 0;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (x == 1) {
                ones++;
            }
            int gain = (x == 0) ? 1 : -1;
            if (i == 0) {
                cur = gain;
                max = gain;
            } 
            else {
                cur = Math.max(gain, cur + gain);
                max = Math.max(max, cur);
            }
        }
        System.out.println(ones + max);
        sc.close();
    }
}