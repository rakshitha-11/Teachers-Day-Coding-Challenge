import java.util.*;
public class Twins {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // number of coins
        int[] coins = new int[n];
        int total = 0;
        for (int i = 0; i < n; i++) {
            coins[i] = sc.nextInt();
            total += coins[i];
        }
        Arrays.sort(coins); 
        int taken = 0, count = 0;
        for (int i = n - 1; i >= 0; i--) { 
            taken += coins[i];
            count++;
            if (taken > total - taken) {
                break;
            }
        }
        System.out.println(count);
    }
}