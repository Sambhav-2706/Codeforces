import java.util.*;
public class Main{
    static final long MOD = 1000000007L;
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        if(n == 0){
            System.out.println(1);
            return;
        }
        long p = power(2, n-1);
        long ans = (p*((2*p + 1) % MOD)) % MOD;
        System.out.println(ans);
    }
    static long power(long a, long b){
        long res = 1;
        a %= MOD;
        while(b>0){
            if((b & 1) == 1){
                res = (res*a) % MOD;
            }
            a = (a*a) % MOD;
            b >>= 1;
        }
        return res;
    }
}