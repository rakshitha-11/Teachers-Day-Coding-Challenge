import java.util.Scanner;
public class StonesontheTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s= sc.nextInt();
        String c = sc.next();
        int ans=0 ;
        for (int i =0; i<=c.length()-2  ;i++){
            if (c.charAt(i)==c.charAt(i+1)){
                ans++ ;
            }
        }
        System.out.println(ans);
    }
}