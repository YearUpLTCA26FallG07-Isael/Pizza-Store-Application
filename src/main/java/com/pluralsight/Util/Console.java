package com.pluralsight.Util;
import com.pluralsight.Screens.Order;
import com.pluralsight.Toppings.Topping;
import java.util.ArrayList;

import java.util.Scanner;

public class Console {

    private static Scanner scanner = new Scanner(System.in);

    public static int promptForInt(String message) {

        while (true) {

            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine().trim());

            } catch (NumberFormatException e) {
                displayMessage("Invalid input. Please enter a number.\n");
            }
        }
    }

    public static void displayMenu() {
        System.out.println("========================================");
        System.out.println("           SLICES OF BROOKLYN");
        System.out.println("========================================");
        System.out.println("[1] New Order");
        System.out.println("[0] Exit");
    }

    public static void displayMessage(String message) {
        System.out.println(message);
    }

    public static void displayOrderMenu() {
        System.out.println("========================================");
        System.out.println("               ORDER MENU");
        System.out.println("========================================");
        System.out.println("  [1] Add Pizza");
        System.out.println("  [2] Add Drink");
        System.out.println("  [3] Add Garlic Knots");
        System.out.println("  [4] Add Pasta");
        System.out.println("----------------------------------------");
        System.out.println("  [5] Checkout");
        System.out.println("  [0] Cancel Order");
        System.out.println("----------------------------------------");
        System.out.println("  Items in order: " + Order.getItems().size());
        System.out.printf("  Current total: $%.2f%n", Order.getTotal());
        System.out.println("========================================");
    }

    public static void displayCrustMenu() {
        System.out.println("========================================");
        System.out.println("             SELECT CRUST");
        System.out.println("========================================");
        System.out.println("[0] Cancel");
        System.out.println("[1] Regular Crust");
        System.out.println("[2] Thin Crust");
        System.out.println("[3] Thick Crust");
        System.out.println("[4] cauliflower Crust");
    }

    public static void displaySizeMenu() {
        System.out.println("========================================");
        System.out.println("              SELECT SIZE");
        System.out.println("========================================");
        System.out.println("[1] 8 Inch  - $8.50");
        System.out.println("[2] 12 Inch - $12.00");
        System.out.println("[3] 16 Inch - $16.50");
    }

    public static void displayMeatMenu(String size) {

        double price = 0;
        double extra = 0;

        switch (size) {
            case "8 Inch":
                price = 1.00;
                extra = 0.50;
                break;
            case "12 Inch":
                price = 2.00;
                extra = 1.00;
                break;
            case "16 Inch":
                price = 3.00;
                extra = 1.50;
                break;
        }

        System.out.println("========================================");
        System.out.println("             SELECT MEATS");
        System.out.println("========================================");
        System.out.printf("[1] Pepperoni - $%.2f%n", price);
        System.out.printf("[2] Sausage   - $%.2f%n", price);
        System.out.printf("[3] Bacon     - $%.2f%n", price);
        System.out.printf("[4] Chicken   - $%.2f%n", price);
        System.out.printf("[5] Ham       - $%.2f%n", price);
        System.out.printf("[6] Meatball  - $%.2f%n", price);
        System.out.println("[0] Done");
        System.out.printf("%nExtra Meat: $%.2f%n", extra);
    }

    public static void displayCheeseMenu(String size) {

        double price = 0;
        double extra = 0;

        switch (size) {
            case "8 Inch":
                price = 0.75;
                extra = 0.30;
                break;
            case "12 Inch":
                price = 1.50;
                extra = 0.60;
                break;
            case "16 Inch":
                price = 2.25;
                extra = 0.90;
                break;
        }

        System.out.println("============================");
        System.out.println("       SELECT CHEESES");
        System.out.println("============================");
        System.out.printf("[1] Mozzarella  - $%.2f%n", price);
        System.out.printf("[2] Parmesan   - $%.2f%n", price);
        System.out.printf("[3] Ricotta    - $%.2f%n", price);
        System.out.printf("[4] Goat Cheese - $%.2f%n", price);
        System.out.printf("[5] Feta       - $%.2f%n", price);
        System.out.println("[0] Done");
        System.out.printf("%nExtra Cheese: $%.2f%n", extra);
    }

    public static void displayOtherToppingsMenu() {
        System.out.println("============================");
        System.out.println("    SELECT OTHER TOPPINGS");
        System.out.println("============================");
        System.out.println("[1] Onions       - Free");
        System.out.println("[2] Mushrooms    - Free");
        System.out.println("[3] Bell Peppers - Free");
        System.out.println("[4] Olives       - Free");
        System.out.println("[5] Tomatoes     - Free");
        System.out.println("[6] Spinach      - Free");
        System.out.println("[7] Basil        - Free");
        System.out.println("[8] Pineapple    - Free");
        System.out.println("[9] Anchovies    - Free");
        System.out.println("[0] Done");
    }

    public static void displaySauceMenu() {
        System.out.println("============================");
        System.out.println("       SELECT SAUCES");
        System.out.println("============================");
        System.out.println("[1] Marinara  - Free");
        System.out.println("[2] Alfredo   - Free");
        System.out.println("[3] Pesto      - Free");
        System.out.println("[4] BBQ        - Free");
        System.out.println("[5] Buffalo    - Free");
        System.out.println("[6] Olive Oil  - Free");
        System.out.println("[0] Done");
    }

    public static void displayStuffedCrustMenu() {
        System.out.println("============================");
        System.out.println("       STUFFED CRUST");
        System.out.println("============================");
        System.out.println("Would you like stuffed crust?");
        System.out.println("[1] Yes");
        System.out.println("[0] No");
    }

    public static void displayPizzaTypeMenu() {
        System.out.println("========================================");
        System.out.println("           SELECT PIZZA TYPE");
        System.out.println("========================================");
        System.out.println("[1] Build Your Own Pizza");
        System.out.println("[2] Margherita");
        System.out.println("[3] Veggie");
        System.out.println("[0] Cancel");
        System.out.println("========================================");
    }

    public static void displaySignaturePizzaMenu() {
        System.out.println("========================================");
        System.out.println("        CUSTOMIZE SIGNATURE PIZZA");
        System.out.println("========================================");
        System.out.println("[1] Add Toppings");
        System.out.println("[2] Confirm Pizza");
        System.out.println("[0] Cancel");
        System.out.println("========================================");
    }

    public static void displayAddToppingsMenu() {
        System.out.println("========================================");
        System.out.println("             ADD TOPPINGS");
        System.out.println("========================================");
        System.out.println("[1] Add Meats");
        System.out.println("[2] Add Cheeses");
        System.out.println("[3] Add Regular Toppings");
        System.out.println("[4] Add Sauces");
        System.out.println("[0] Back");
        System.out.println("========================================");
    }

    public static void displayDrinkSizeMenu() {
        System.out.println("============================");
        System.out.println("     SELECT DRINK SIZE");
        System.out.println("============================");
        System.out.println("[0] Cancel");
        System.out.println("[1] Small  - $2.00");
        System.out.println("[2] Medium - $2.50");
        System.out.println("[3] Large  - $3.00");
    }

    public static void displayDrinkFlavorMenu() {
        System.out.println("============================");
        System.out.println("     SELECT DRINK FLAVOR");
        System.out.println("============================");
        System.out.println("[1] Coca-Cola");
        System.out.println("[2] Sprite");
        System.out.println("[3] Fanta");
        System.out.println("[4] Dr Pepper");
        System.out.println("[5] Lemonade");
        System.out.println("[6] Water");
    }

    public static void displayGarlicKnotsMenu() {
        System.out.println("============================");
        System.out.println("        GARLIC KNOTS");
        System.out.println("============================");
        System.out.println("Garlic Knots - $1.50 each");
    }

    public static void displayPastaSizeMenu() {
        System.out.println("============================");
        System.out.println("     SELECT PASTA SIZE");
        System.out.println("============================");
        System.out.println("[0] Cancel");
        System.out.println("[1] Small  - $7.50");
        System.out.println("[2] Medium - $10.50");
        System.out.println("[3] Large  - $13.50");
    }

    public static void displayPastaFlavorMenu() {
        System.out.println("============================");
        System.out.println("    SELECT PASTA FLAVOR");
        System.out.println("============================");
        System.out.println("[1] Marinara");
        System.out.println("[2] Alfredo");
        System.out.println("[3] Pesto");
        System.out.println("[4] Meat Sauce");
        System.out.println("[5] Vodka Sauce");
        System.out.println("[6] Garlic and Olive Oil");
    }

    public static void displayCheckoutMenu() {
        System.out.println("=======================================");
        System.out.println("               CHECKOUT");
        System.out.println("=======================================");

        Order.displayOrder();

        System.out.println("=======================================");
        System.out.println("[1] Confirm Order");
        System.out.println("[0] Cancel Order");
        System.out.println("---------------------------------------");
    }

    public static String formatReceiptItem(String item, double price) {
        return String.format("%-30s %8s", item,
                String.format("$%.2f", price));
    }

    public static void pressEnterToContinue() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
        System.out.println();
    }


}