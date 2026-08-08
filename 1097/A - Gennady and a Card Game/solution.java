import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String table = sc.next();
        char rank = table.charAt(0);
        char suit = table.charAt(1);
        for (int i = 0; i < 5; i++) {
            String card = sc.next();
            if (card.charAt(0) == rank || card.charAt(1) == suit) {
                System.out.println("YES");
                return;
            }
        }
        System.out.println("NO");
    }
}