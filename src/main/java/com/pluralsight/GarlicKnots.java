package com.pluralsight;

public class GarlicKnots extends Food {

    private int quantity;

    public void selectQuantity() {

        while (quantity <= 0) {

            Console.displayGarlicKnotsMenu();

            quantity = Console.promptForInt("Enter quantity: ");

            if (quantity <= 0) {
                Console.displayMessage("Invalid quantity. Try again.\n");
            }
        }

        Console.displayMessage("Garlic knots selected: " + quantity + "\n");
    }

    @Override
    public double getPrice() {
        return quantity * 1.50;
    }
    @Override
    public String toString() {
        return "Garlic Knots: " + quantity;
    }
    @Override
    public String getReceiptDetails() {

        return "Garlic Knots: " + quantity + "\n" +
                String.format("Price: $%.2f\n", getPrice());
    }
}
