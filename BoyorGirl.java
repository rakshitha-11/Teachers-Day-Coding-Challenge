import java.util.Scanner;
public class BoyorGirl {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int cnt = 0 ;
        String temp = "" ;
        for(int i = 0 ; i < s.length() ; i++){
            if(!temp.contains(""+ s.charAt(i)) ){
                temp += s.charAt(i);
                cnt++;
            }
        }
        if (cnt%2==0){
            System.out.println("CHAT WITH HER!");
        }
        else {
            System.out.println("IGNORE HIM!");
        }
    }
 
}