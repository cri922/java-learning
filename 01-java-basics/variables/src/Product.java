/*
 *   Write a Product program that represents a warehouse product:
 *        1. Declare: name (String), quantity (int), price (double), available (boolean), and a category letter
 *           (char).
 *        2. Declare a VAT_RATE constant for VAT.
 *        3. Calculate the total stock value (quantity × price) and the same value including VAT.
 *        4. Print one line for each piece of information, in a readable format.
 */

public class Product {
    public static void main(String[] args) {
        String name = "Wireless Mouse";
        int quantity = 25;
        double price = 19.99;
        boolean isAvailable = true;
        char category = 'E';
        final double VAT_RATE = 0.24;

        double netValue = quantity * price;
        double total = netValue * (1 + VAT_RATE);

        System.out.println("The product name is: " + name);
        System.out.println("The product quantity is: " + quantity);
        System.out.printf("The product price is: %.2f%n", price);
        System.out.println("Availability: " + isAvailable);
        System.out.println("The product category is: " + category);
        System.out.println("VAT: " + Math.round(VAT_RATE * 100 ) + "%");
        System.out.printf("The total stock value is: %.2f%n", netValue);
        System.out.printf("The total value with VAT is: %.2f%n", total);
    }
}
