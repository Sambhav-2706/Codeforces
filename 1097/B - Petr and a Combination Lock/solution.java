import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n;i++){
            arr[i] = sc.nextInt();
        }
        int total = 1<<n;
        for(int i=0; i<total; i++){
            int angle = 0;
            for(int j=0; j<n; j++){
                if((i & (1<<j)) != 0){
                    angle += arr[j];
                }
                else{
                    angle -= arr[j];
                }
            }
            if(angle % 360 == 0){
                System.out.println("YES");
                return;
            }
        }
        System.out.println("NO");
    }
}