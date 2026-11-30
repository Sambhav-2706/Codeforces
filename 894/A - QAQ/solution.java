import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int ans = qaq(s);
        System.out.print(ans);
    }
    public static int qaq(String s){
        int Q = 0;
        for(char ch : s.toCharArray()){
            if(ch == 'Q'){
                Q++;
            }
        }
        int count = 0;
        int x = 0;
        for(char ch : s.toCharArray()){
            if(ch == 'Q'){
                x++;
            }
            else if(ch == 'A'){
                count += x*(Q-x);
            }
        }
        return count;
    }
}