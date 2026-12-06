import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while(t>0){
            int n = sc.nextInt();
            int q = sc.nextInt();
            long x = 0;
            long prev = 0;
            for(int i=0; i<n; i++){
                long cur = sc.nextLong();
                if(cur>prev){
                    x += cur - prev;
                }
                prev = cur;
            }
            sb.append(x).append('
');
            t--;
        }
        System.out.print(sb);
    }
}