import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String t = sc.next();
        int count0 = 0, count1 = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '0') count0++;
            else count1++;
        }
        int m = t.length();
        int[] arr = new int[m];
        int len = 0;
        int i = 1;
        while (i < m) {
            if (t.charAt(i) == t.charAt(len)) {
                len++;
                arr[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = arr[len - 1];
                } else {
                    arr[i] = 0;
                    i++;
                }
            }
        }
        int y = arr[m - 1];
        StringBuilder sb = new StringBuilder(s.length());
        int x = 0;
        while (count0 > 0 && count1 > 0) {
            char c = t.charAt(x);
            if (c == '0') {
                sb.append('0');
                count0--;
            } else {
                sb.append('1');
                count1--;
            }
            x++;
            if (x == m) {
                x = y;
            }
        }
        while (count0 > 0) {
            sb.append('0');
            count0--;
        }
        while (count1 > 0) {
            sb.append('1');
            count1--;
        }
        System.out.println(sb.toString());
    }
}