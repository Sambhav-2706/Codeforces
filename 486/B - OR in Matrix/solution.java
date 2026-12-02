import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        
        int[][] B = new int[m][n];
        boolean[] rZero = new boolean[m];
        boolean[] cZero = new boolean[n];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                B[i][j] = sc.nextInt();
                if(B[i][j] == 0){
                    rZero[i] = true;
                    cZero[j] = true;
                }
            }
        }
        
        int[][] A = new int[m][n];
        boolean[] rOne = new boolean[m];
        boolean[] cOne = new boolean[n];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(!rZero[i] && ! cZero[j]){
                    A[i][j] = 1;
                    rOne[i] = true;
                    cOne[j] = true;
                }
            }
        }
 
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                int x = (rOne[i] || cOne[j]) ? 1 : 0;
                if(B[i][j] != x){
                    System.out.println("NO");
                    return;
                }
            }
        }
        System.out.println("YES");
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                System.out.print(A[i][j] + " ");
            }
            System.out.println();
        }
    }
}