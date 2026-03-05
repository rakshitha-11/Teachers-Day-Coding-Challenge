import java.util.Scanner;
public class PetyaStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String one = sc.nextLine(); one = one.toLowerCase();
        String two = sc.nextLine(); two = two.toLowerCase();
        int result = one.compareTo(two);
            if (result<0 ) {
                System.out.print(-1);
            }
            else if (result>0 ) {
                System.out.println(1);
            }
            else {
                System.out.println(0);
            }
    }
}