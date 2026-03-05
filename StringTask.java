import java.util.Scanner;
public class StringTask {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        s= s.toLowerCase();
        s= s.replaceAll("[aeiouy]", "");
        StringBuilder result = new StringBuilder();
        for (int i=0 ; i<s.length() ; i++){
            result.append(".");
            result.append(s.charAt(i));
        }
        System.out.println(result);
    }
}