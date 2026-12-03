import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
 
        int x = Integer.bitCount(n);
        if(k<x || n<k){
            System.out.print("NO");
            return;
        }
 
        int[] freq = new int[31];
        for(int i=0; i<31; i++){
            if((n&(1<<i)) != 0){
                freq[i] = 1;
            }
        }
 
        for(int i=30; i>=1 && x<k; i--){
            while(freq[i]>=1 && x<k){
                freq[i]--;
                freq[i-1] += 2;
                x++;
            }
        }
 
        System.out.println("YES");
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<31; i++){
            for(int j=0; j<freq[i]; j++){
                sb.append(1 << i).append(" ");
            }
        }
        System.out.println(sb.toString().trim());
    }
}