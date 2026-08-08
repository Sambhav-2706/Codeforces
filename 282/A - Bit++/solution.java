import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            return;
        }
        int n = scanner.nextInt();
        int x = 0;
        for (int i = 0; i < n; i++) {
            String str = scanner.next();
            if (str.charAt(1) == '+') {
                if(str.charAt(0) == '+'){
                    ++x;
                }
                else{
                    x++;
                }
            } else {
                if(str.charAt(0) == '-'){
                    --x;
                }
                else{
                    x--;
                }
            }
        }
        System.out.println(x);
        scanner.close();
    }
}