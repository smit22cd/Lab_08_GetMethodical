import java.util.Scanner;

public class CheckOut {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double totalCost = 0;
        boolean hasMoreItems;

        do {

            double itemPrice = SafeInput.getRangedDouble(in, "Enter the price of your item", 0.50, 10.00);
            totalCost += itemPrice;


            hasMoreItems = SafeInput.getYNConfirm(in, "Do you have more items?");

        } while (hasMoreItems);


        System.out.printf("\nYour total cost is: $%.2f\n", totalCost);
    }
}