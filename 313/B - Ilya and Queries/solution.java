import java.io.*;
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int n = s.length();
        int[] count = new int[n];
        for(int i=1; i<n; i++){
            count[i] = count[i-1];
            if(s.charAt(i) == s.charAt(i-1)){
                count[i]++;
            }
        } 
        int m = sc.nextInt();
        while(m > 0){
            int l = sc.nextInt();
            int r = sc.nextInt();
            System.out.println(count[r-1]-count[l-1]);
            m--;
        }
    }
}