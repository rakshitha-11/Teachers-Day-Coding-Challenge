import java.util.Scanner;
public class Presents {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), min =0, max=0 ;
        int[] a= new int[n] ;
        for (int i = 0 ; i < n ; i++) {
            a[i]= sc.nextInt();
            if (a[i]>a[max]){
                max=i;
            }
            if (a[i]<= a[min]){
                min=i;
            }
        }
        int ans = max + (n - 1 - min);
        if (max > min) {
            ans--;
        }
        System.out.println(ans);
 
    }
}