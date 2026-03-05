import java.util.Scanner;
 
public class QueueAtTheSchool {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();   
        int t = sc.nextInt();
        String s = sc.next();
        
        for (int i = 0; i < t; i++) {
            s = s.replace("BG", "GB");
        }
        
        System.out.println(s);
    }
}