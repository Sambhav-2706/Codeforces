import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=0; i<t; i++){
            int n = sc.nextInt();
            String s = sc.next();
            long x = mov(s, n);
            System.out.println(x);
        }
    }
    static long mov(String s, int n){
        long count = 0L;
        int x = 1;
        int pos = 0;
        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            if(i>0){
                char prev = s.charAt(i-1);
                if((ch == 'L' || ch == 'R') != (prev == 'L' || prev == 'R')){
                    x = 1;
                    pos = 0;
                }
            }
            if(ch=='R' || ch=='U'){
                count += (x-1) - pos;
                pos = x;
                x++;
            }
            else{
                count += pos;
                pos = 0;
                x++;
            }
            
        }
        return count;
    } 
}