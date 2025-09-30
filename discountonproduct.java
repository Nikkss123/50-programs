package CHAPTER1;
import java.util.*;
public class discountonproduct {


public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    // Get product price from the user
    System.out.print("Enter the original price of the product: ");
    double originalPrice = scanner.nextDouble();

    // Get discount percentage from the user
    System.out.print("Enter the discount percentage (e.g., 15 for 15%): ");
    double discountPercentage = scanner.nextDouble();

    // Calculate the discount amount
    double discountAmount = (originalPrice * discountPercentage) / 100;

    // Calculate the final price after discount
    double finalPrice = originalPrice - discountAmount;

    // Display the results
    System.out.println("\n--- Discount Calculation Results ---");
    System.out.println("Original Price: $" + String.format("%.2f", originalPrice));
    System.out.println("Discount Percentage: " + String.format("%.2f", discountPercentage) + "%");
    System.out.println("Discount Amount: $" + String.format("%.2f", discountAmount));
    System.out.println("Final Price After Discount: $" + String.format("%.2f", finalPrice));

    scanner.close();
}

}
