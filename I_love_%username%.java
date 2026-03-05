import java.util.Scanner;
public class ILoveusername {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int first = sc.nextInt();
        int max = first;
        int min = first;
        int a = 0 ;
        for (int i =1 ; i < n; i++) {
            int m = sc.nextInt();
            if (m > max) {
                a++;
                max = m;
            }
            else if (m < min) {
                a++ ;
                min = m ;
            }
        }
        System.out.println(a);
    }
}