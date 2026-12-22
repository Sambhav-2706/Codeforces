import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        Arrays.sort(a);
        if ((long) a[n - 1] >= (long) a[n - 2] + a[n - 3]) {
            System.out.println("NO");
            return;
        }
        int temp = a[n - 1];
        a[n - 1] = a[n - 2];
        a[n - 2] = temp;
        StringBuilder sb = new StringBuilder();
        sb.append("YES
");
        for (int i = 0; i < n; i++) {
            sb.append(a[i]).append(i == n - 1 ? "" : " ");
        }
        System.out.println(sb.toString());
    }
}