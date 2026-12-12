import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=0; i<t; i++){
            int n = sc.nextInt();
            int[] arr = new int[n];
            for(int j=0; j<n; j++){
                arr[j] = sc.nextInt();
            }
            int x = min(arr);
            System.out.println(x);
        }
    }
    static int min(int[] arr){
        int x = Integer.MAX_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]%3==0 || arr[i]%3==1){
                if(x>arr[i]){
                    x = arr[i];
                }
            }
        }
        if(x>15){
            return -1;
        }
        return x;
    }
}