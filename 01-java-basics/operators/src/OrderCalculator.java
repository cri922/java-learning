/*
 * EXERCISE: OrderCalculator
 * Location: 01-java-basics/operators
 *
 * Given the following values:
 *   int    items             = 47;
 *   int    boxSize           = 6;
 *   double pricePerItem      = 8.50;
 *   double discountPercent   = 15;
 *
 * Write a program that prints:
 *   1. The number of boxes needed (rounded up) and the number of items
 *      in the last box.
 *   2. The total price before the discount.
 *   3. The total price after the discount, formatted with 2 decimals.
 *   4. The percentage of FULL boxes out of the total number of boxes
 *      (as a double, with 1 decimal).
 */

public class OrderCalculator {
    public static void main(String[] args) {

        final int PERCENT_BASE = 100;
        int items = 47;
        int boxSize = 6;
        double pricePerItem = 8.50;
        double discountPercent = 15;

        if (items <= 0) {
            System.out.println("No items to ship: nothing to calculate.");
        } else {
            int boxesNeeded = (items + (boxSize - 1)) / boxSize;
            int itemsInTheLastBox = boxSize - ((boxesNeeded * boxSize) - items);
            double totalPrice = items * pricePerItem;
            double totalPriceDiscounted = totalPrice - (totalPrice * (discountPercent / PERCENT_BASE));
            int fullBoxes = items / boxSize;
            double percentageFullBoxes = ((double) fullBoxes / boxesNeeded) * PERCENT_BASE;

            System.out.println("The boxes needed are: " + boxesNeeded);
            System.out.println("The items in the last box are: " + itemsInTheLastBox);
            System.out.printf("Total price without discount: $%.2f%n", totalPrice);
            System.out.printf("Total price with discount: $%.2f%n", totalPriceDiscounted);
            System.out.printf("The percentage of FULL boxes out of the total number of boxes is: %.1f%%%n", percentageFullBoxes);
        }
    }
}
