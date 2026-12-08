import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=0; i<t; i++){
            long a = sc.nextLong();
            long k = sc.nextLong();
            long x = seq(a, k);
            System.out.println(x);
        }
    }
    public static long seq(long a, long k){
        while(k>1){
            long max = 0;
            long min = 9;
            long temp = a;
            while(temp>0){
                long digit = temp % 10;
                if(digit < min){
                    min = digit;
                }
                if(digit > max){
                    max = digit;
                }
                temp /= 10;
            }
            if(min == 0){
                break;
            }
            a += (min*max);
            k--;
        }
        return a;
    }
}