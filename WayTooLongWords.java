import java.util.Scanner;
public class WayTooLongWords {
    public static void main (String[] args){
        Scanner input = new Scanner (System.in);
        int lines= input.nextInt();
        for (int i=0; i<lines; i++){
            String s = input.next();
            int leng = s.length();
            if (leng > 10){
                System.out.println(s.charAt(0) + String.valueOf(leng-2) + s.charAt(leng-1));
            }
            else{
                System.out.println(s);
            }
        }
    }
}