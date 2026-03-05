import java.util.Scanner;
public class PanoramixsPrediction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int next =0 ;
        for (int i = n+1 ; i <=50; i++) {
            int count =0 ;
            for (int j = 2 ; j<=i ; j++) {
                if (i % j == 0) {
                    count++;
                }
            }
            if (count == 1) {
                next = i;
                break;
            }
        }
        if (next == m){
            System.out.println("YES");
        }
        else {
            System.out.println("NO");
        }
    }
}