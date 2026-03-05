import java.util.Scanner;
public class NearlyLuckyNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String num = sc.next();    // input number as string
        int count = 0;
        // count lucky digits
        for (int i = 0; i < num.length(); i++) {
            char c = num.charAt(i);
            if (c == '4' || c == '7') {
                count++;
            }
        }
        String cntStr = String.valueOf(count);
        boolean isLucky = true;
        for (int i = 0; i < cntStr.length(); i++) {
            if (cntStr.charAt(i) != '4' && cntStr.charAt(i) != '7') {
                isLucky = false;
                break;
            }
        }
        if (isLucky && count > 0) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}