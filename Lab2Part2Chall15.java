import java.util.Scanner;
/**
 * This is my fourth java app using Scanner methods. It will calculate the
 * total cost of purchasing stock, including commission.
 *
 * @author Amelia Durand, adurandamador@student.sdccd.edu
 * @since 2/18/2026, (Amelia Durand, v1.0)
 * @version v1.0
 */

public class Lab2Part2Chall15
{
    public static void main(String[] args)
    {
        final double COMMISSION_RATE = 0.02;
        
        int numberOfShares;
        double pricePerShare;
        double stockCost;
        double commission;
        double totalCost;
        
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter number of shares purchased: ");
        numberOfShares = keyboard.nextInt();
        
        System.out.print("Enter price per share: $");
        pricePerShare = keyboard.nextDouble();
        
        stockCost = numberOfShares * pricePerShare;
        commission = stockCost * COMMISSION_RATE;
        totalCost = stockCost + commission;
        
        System.out.println("Total cost of shares are: $" + stockCost);
        System.out.println("Commission cost is: $" + commission);
        System.out.println("Total cost is: $" + totalCost);
    }
}