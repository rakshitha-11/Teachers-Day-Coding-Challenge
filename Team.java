import java.util.Scanner;
public class Team {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int problems= input.nextInt();
        int ans=0;
        for (int i = 0; i < problems; i++) {
            int ones=0 ;
            for (int j = 0; j < 3; j++) {
                int n = input.nextInt();
                if (n==1) {
                    ones=ones+1;
                }
            }
            if (ones>=2) {
                ans=ans+1;
            }
        }
        System.out.println(ans);
    }
}