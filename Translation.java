import java.util.Scanner;
public class Translation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String t = sc.nextLine();
        String rev = "" ;
        for (int i = s.length()-1; i>=0 ; i--) {
            rev =rev+ s.charAt(i);
        }
        if(rev.equals(t)){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
    }
}