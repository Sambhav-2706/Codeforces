import java.util.*;
public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int k = sc.nextInt();
    int i = -1;
    int[] arr1 = new int[n];
    while (++i < n) {
        arr1[i] = sc.nextInt();
    }
    i = -1;
    int[] arr2 = new int[n];
    while (++i < n){
        arr2[i] = sc.nextInt();
    }
    int count = 0;
    while (true) {
        i = -1;
        while (++i < n) {
            if (arr2[i] >= arr1[i]) {
                arr2[i] -= arr1[i];
            } 
            else {
                int req = arr1[i] - arr2[i];
                k -= req;
                arr2[i] = 0;
            }
        }
        if (k < 0) {
            break;
        }
        count++;
    }
    System.out.print(count);
  }
}