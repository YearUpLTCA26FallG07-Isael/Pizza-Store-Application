package com.pluralsight.Screens;
import com.pluralsight.Food.Drink;
import com.pluralsight.Food.Food;
import com.pluralsight.Food.GarlicKnots;
import com.pluralsight.Food.Pizza;
import com.pluralsight.Util.Console;
import com.pluralsight.Food.Pasta;

import java.util.ArrayList;

public class Order {

    private static ArrayList<Food> items = new ArrayList<>();

    public static void display() {

        int choice = -1;

        while (choice != 0) {

            Console.displayOrderMenu();

            choice = Console.promptForInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addPizza();
                    break;

                case 2:
                    addDrink();
                    break;

                case 3:
                    addGarlicKnots();
                    break;

                case 4:
                    addPasta();
                    break;

                case 5:
                    if (items.isEmpty()) {
                        Console.displayMessage("No order created.\n");
                    } else {
                        checkout();
                        choice = 0;
                    }
                    break;1


                case 0:
                    cancelOrder();
                    Console.displayMessage("Order was canceled.\n");
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.");
            }
        }
    }

    public static void addPizza() {
        Pizza pizza = new Pizza();

        if (!pizza.selectCrust()) {
            return;
        }
        pizza.selectSize();
        pizza.selectCrust();
        pizza.selectMeats();
        pizza.selectCheeses();
        pizza.selectOtherToppings();
        pizza.selectSauces();
        pizza.selectStuffedCrust();

        items.add(pizza);
    }

    public static void addDrink() {

        Drink drink = new Drink();

        if (!drink.selectSize()) {
            return;
        }

        drink.selectSize();
        drink.selectFlavor();

        items.add(drink);
    }

    public static void addGarlicKnots() {

        GarlicKnots garlicKnots = new GarlicKnots();

        if (!garlicKnots.selectQuantity()) {
            return;
        }

        items.add(garlicKnots);
    }

    public static void addPasta() {

        Pasta pasta = new Pasta();

        if (!pasta.selectSize()) {
            return;
        }

        pasta.selectFlavor();

        items.add(pasta);

        Console.displayMessage("Pasta was added to your order.\n");
    }

    public static void displayOrder() {

        Console.displayMessage("========== ORDER DETAILS ==========");

        for (Food food : items) {
            Console.displayMessage(food.getReceiptDetails());
        }

        Console.displayMessage("==================================");
        Console.displayMessage(String.format("Total Price: $%.2f\n", getTotal()));
    }

    public static void checkout() {
        Checkout.display();
    }

    public static void cancelOrder() {
        items.clear();
    }

    public static double getTotal() {

        double total = 0;

        for (Food food : items) {
            total += food.getPrice();
        }

        return total;
    }
    public static ArrayList<Food> getItems() {
        return items;
    }
}
