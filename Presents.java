import java.util.Scanner;
 
public class Presents {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] p = new int[n];
        int[] result = new int[n];
        // read who gives to whom
        for (int i = 0; i < n; i++) {
            p[i] = sc.nextInt();
        }
 
        // find who received from whom
        for (int i = 0; i < n; i++) {
            result[p[i] - 1] = i + 1;
        }
        // print the result
        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
    }
}