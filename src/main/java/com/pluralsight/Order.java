package com.pluralsight;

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
                    checkout();
                    choice = 0;
                    break;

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

        pizza.selectCrust();
        pizza.selectSize();
        pizza.selectMeats();
        pizza.selectCheeses();
        pizza.selectOtherToppings();
        pizza.selectSauces();
        pizza.selectStuffedCrust();

        items.add(pizza);
    }

    public static void addDrink() {

        Drink drink = new Drink();

        drink.selectSize();
        drink.selectFlavor();

        items.add(drink);
    }

    public static void addGarlicKnots() {

        GarlicKnots garlicKnots = new GarlicKnots();

        garlicKnots.selectQuantity();

        items.add(garlicKnots);
    }

    public static void displayOrder() {

        Console.displayMessage("========== ORDER DETAILS ==========\n");

        for (Food food : items) {
            Console.displayMessage(food.toString());
            Console.displayMessage(String.format("Price: $%.2f\n", food.getPrice()));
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
