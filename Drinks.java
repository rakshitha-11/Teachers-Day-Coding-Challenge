import java.util.Scanner;
 
public class Drinks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int n = sc.nextInt();      // number of drinks
        double sum = 0;
 
        for (int i = 0; i < n; i++) {
            int percent = sc.nextInt();  // percentage of orange in each drink
            sum += percent;
        }
 
        double result = sum / n;   // average percentage
        System.out.println(result);
    }
}