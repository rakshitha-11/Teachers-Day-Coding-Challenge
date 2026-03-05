import java.util.Scanner;
import java.util.Arrays;
public class HelpfulMaths {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();                    // input = 3+2+1
        String[] numbers=input.split("\\+");      //numbers = ["3" , "2" , "1"]
        Arrays.sort(numbers);                           //numbers = ["1" , "2" , "3"]
 
        for (int i = 0; i <numbers.length ; i++) {
            System.out.print( numbers[i] );
            if (i != numbers.length-1 ){
                System.out.print("+");
            }
 
        }
    }
}