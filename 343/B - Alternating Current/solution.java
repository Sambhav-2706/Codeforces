import java.util.*;
public class Main{
    public static void main(String[] args){
        Stack<Character> stack = new Stack<>();
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        for(char ch : str.toCharArray()){
            if(stack.empty() || stack.peek()!=ch){
                stack.push(ch);
            }
            else{
                stack.pop();
            }
        }
        if(stack.empty()){
            System.out.print("Yes");
        }
        else{
            System.out.print("No");
        }
        sc.close();
    }
}