import java.util.Scanner;
public class UltraFastMathematician {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();   // first binary string
        String b = sc.next();   // second binary string
        StringBuilder result = new StringBuilder();
        // compare each position
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) == b.charAt(i)) {
                result.append("0");
            } else {
                result.append("1");
            }
        }
 
        System.out.println(result.toString());
    }
}