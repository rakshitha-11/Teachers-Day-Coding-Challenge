import java.util.Scanner;
 
public class PetyaCountryside {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] h = new int[n];
        
        for (int i = 0; i < n; i++) {
            h[i] = sc.nextInt();
        }
        
        int maxWatered = 0;
        
        // Try starting at each position
        for (int i = 0; i < n; i++) {
            int count = 1;  // starting flowerbed
            
            // go left
            for (int j = i - 1; j >= 0; j--) {
                if (h[j] <= h[j + 1]) {
                    count++;
                } else {
                    break;
                }
            }
            
            // go right
            for (int j = i + 1; j < n; j++) {
                if (h[j] <= h[j - 1]) {
                    count++;
                } else {
                    break;
                }
            }
            
            // update max
            maxWatered = Math.max(maxWatered, count);
        }
        
        System.out.println(maxWatered);
    }
}