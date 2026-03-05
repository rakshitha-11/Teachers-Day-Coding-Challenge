import java.util.Scanner;
 
public class SoldierAndBananas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int k = sc.nextInt(); // cost of first banana
        int n = sc.nextInt(); // dollars he has
        int w = sc.nextInt(); // number of bananas
 
        // formula for sum of first w natural numbers
        int totalCost = k * w * (w + 1) / 2;
 
        int borrow = totalCost - n;
        if (borrow < 0) borrow = 0;
 
        System.out.println(borrow);
    }
}