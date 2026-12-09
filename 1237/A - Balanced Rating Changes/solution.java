import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean x = true;
        for(int i=0; i<n; i++){
            int a = sc.nextInt();
            if(a % 2 == 0){
                System.out.println(a/2);
            }
            else{
                int y = Math.floorDiv(a, 2);
                if(x){
                    System.out.println(y+1);
                }
                else{
                    System.out.println(y);
                }
                x = (!x);
            }
        }
    }
}