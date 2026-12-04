package com.pluralsight.Food;
import com.pluralsight.Util.Console;

public class GarlicKnots extends Food {

    private int quantity;

    public boolean selectQuantity() {

        while (quantity <= 0) {

            Console.displayGarlicKnotsMenu();

            quantity = Console.promptForInt("Enter quantity: ");

            if (quantity == 0) {
                Console.displayMessage("Garlic knots were canceled.\n");
                return false;
            }

            if (quantity <= 0) {
                Console.displayMessage("Invalid quantity. Try again.\n");
            }
        }
        return true;
    }

    public double getPrice() {
        return quantity * 1.50;
    }

    public String toString() {
        return "Garlic Knots: " + quantity;
    }

    public String getReceiptDetails() {
        return Console.formatReceiptItem(
                "Garlic Knots: " + quantity + " x $1.50", getPrice());
    }
}
