import java.util.Scanner;
public class NextRound {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] scores = new int[n];
 
        for (int i = 0; i < n; i++){
            scores[i] = sc.nextInt();
        }
        int ans = 0;
        for (int j = 0; j<n ; j++){
            if (scores[j] >= scores[k-1] && scores[j]>0 ){
                ans++;
            }
        }
        System.out.println(ans);
    }
}