import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Map<String, Integer> map = new HashMap<>();
        map.put("polycarp", 1);
        int max = 1;
        for (int i = 0; i < n; i++) {
            String reposter = sc.next().toLowerCase();
            sc.next(); 
            String original = sc.next().toLowerCase();
            int cur = map.get(original) + 1;
            map.put(reposter, cur);
            if (cur > max) {
                max = cur;
            }
        }
        System.out.println(max);
    }
}