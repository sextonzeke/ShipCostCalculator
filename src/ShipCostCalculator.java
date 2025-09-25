import java.sql.SQLOutput;
import java.util.Scanner;

public class ShipCostCalculator {
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        double itemPrice = 0.0;
        final double SHIP_RATE = 0.02; // 2% of the item
        final double FREE_SHIP_THRESHOLD = 100.0; // Free shipping for orders under $100
        double shipCost = 0.0;
        double totalCost = 0.0;
        String trash = "";


        System.out.println("Please enter the item price: ");
        if(input.hasNextDouble())
            {
            itemPrice = input.nextDouble();
                input.nextLine(); // Clear newline from buffer
                if (itemPrice >= FREE_SHIP_THRESHOLD)
                {
                    shipCost = 0;
                    totalCost = itemPrice;
                }
                else
                    {
                    shipCost = itemPrice * SHIP_RATE; // Minimum ship cost
                        totalCost = itemPrice + shipCost;
                    }
                System.out.printf("Item price: $%.2f\n", itemPrice);
                System.out.printf("Shipping Cost: $%.2f\n", shipCost);
                System.out.printf("Total Cost: $%.2f\n", totalCost);


            }
        else
            {
                trash = input.nextLine();
                System.out.println("Invalid item price input: " + trash);
                System.out.println("Exiting... Run the program again");
                System.exit(0);
            }


    }
}
