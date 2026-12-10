import java.util.*;
public class Main{
    static long[][] grid;
    static long k;
    static List<Map<Long, Long>> maps = new ArrayList<>();
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        k = sc.nextLong();
        grid = new long[n][m];
        for(int i=0; i<n; i++){
            maps.add(new HashMap<>());
            for(int j=0; j<m; j++){
                grid[i][j] = sc.nextLong();
            }
        }
        int total = n+m-2;
        int half = total/2;
        int rem = total-half;
        fwd(0,0, half, grid[0][0]);
        long x = bkd(n-1, m-1, rem, 0L);
        System.out.println(x);
    }
    static void fwd(int n, int m, int half, long cur){
        if(half == 0){
            Map<Long, Long> row = maps.get(n);
            row.put(cur, row.getOrDefault(cur, 0L) + 1L);
            return;
        }
        if(n+1<grid.length){
            fwd(n+1, m, half-1, cur^grid[n+1][m]);
        }
        if(m+1<grid[0].length){
            fwd(n, m+1, half-1, cur^grid[n][m+1]);
        }
    }
    static long bkd(int n, int m, int rem, long cur){
        if(rem == 0){
            long need = k^cur;
            return maps.get(n).getOrDefault(need, 0L);
        }
        long next = cur^grid[n][m];
        long count = 0;
        if(n-1 >= 0){
            count += bkd(n-1, m, rem-1, next);
        }
        if(m-1 >= 0){
            count += bkd(n, m-1, rem-1, next);
        }
        return count;
    }
}