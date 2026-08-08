import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            int d = str.charAt(i) - '0';
            if (i == 0 && d == 9) {
                ans.append(9);
            } else {
                ans.append(Math.min(d, 9 - d));
            }
        }
 
        System.out.println(ans);
    }
}