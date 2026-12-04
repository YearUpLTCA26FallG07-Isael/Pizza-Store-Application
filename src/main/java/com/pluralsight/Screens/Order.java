package com.pluralsight.Screens;
import com.pluralsight.Food.Drink;
import com.pluralsight.Food.Food;
import com.pluralsight.Food.GarlicKnots;
import com.pluralsight.Food.Pizza;
import com.pluralsight.Util.Console;
import com.pluralsight.Food.Pasta;
import com.pluralsight.SignaturePizzas.Margherita;
import com.pluralsight.SignaturePizzas.Veggie;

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
                        Console.displayMessage("\n[!] No order created.");
                        Console.displayMessage("    Please add an item before checking out.\n");
                        Console.pressEnterToContinue();
                    } else {
                        checkout();
                        choice = 0;
                    }
                    break;

                case 0:
                    cancelOrder();
                    Console.displayMessage("\nOrder was canceled.");
                    Console.pressEnterToContinue();
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.");
            }
        }
    }

    public static void addPizza() {

        int choice = -1;

        while (choice != 0) {

            Console.displayPizzaTypeMenu();

            choice = Console.promptForInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    buildCustomPizza();
                    return;

                case 2:
                    customizeSignaturePizza(new Margherita());
                    return;

                case 3:
                    customizeSignaturePizza(new Veggie());
                    return;

                case 0:
                    Console.displayMessage("Pizza was canceled.");
                    Console.pressEnterToContinue();
                    return;

                default:
                    Console.displayMessage("Invalid option. Try again.");
                    Console.pressEnterToContinue();
            }
        }
    }

    public static void buildCustomPizza() {

        Pizza pizza = new Pizza();

        if (!pizza.selectCrust()) {
            return;
        }

        pizza.selectSize();
        pizza.selectMeats();
        pizza.selectCheeses();
        pizza.selectOtherToppings();
        pizza.selectSauces();
        pizza.selectStuffedCrust();

        items.add(pizza);

        Console.displayMessage("Your pizza was added to your order.");
        Console.pressEnterToContinue();
    }

    public static void customizeSignaturePizza(Pizza pizza) {

        pizza.selectSize();

        int choice = -1;

        while (choice != 0) {

            Console.displayMessage(pizza.getReceiptDetails());

            Console.displayMessage(String.format("Current Price: $%.2f\n", pizza.getPrice()));

            Console.displaySignaturePizzaMenu();

            choice = Console.promptForInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    pizza.addToppings();
                    break;

                case 2:
                    items.add(pizza);
                    Console.displayMessage("Pizza was added to your order.");
                    Console.pressEnterToContinue();
                    return;

                case 0:
                    Console.displayMessage("Pizza was canceled.");
                    Console.pressEnterToContinue();
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.");
                    Console.pressEnterToContinue();
            }
        }
    }

    public static void addDrink() {

        Drink drink = new Drink();

        if (!drink.selectSize()) {
            return;
        }

        drink.selectSize();
        drink.selectFlavor();

        items.add(drink);
        Console.displayMessage("\nYour drink was added to your order.");
        Console.pressEnterToContinue();
    }

    public static void addGarlicKnots() {

        GarlicKnots garlicKnots = new GarlicKnots();

        if (!garlicKnots.selectQuantity()) {
            return;
        }

        items.add(garlicKnots);
        Console.displayMessage("\nYour garlic knots were added to your order.");
        Console.pressEnterToContinue();
    }

    public static void addPasta() {

        Pasta pasta = new Pasta();

        if (!pasta.selectSize()) {
            return;
        }

        pasta.selectFlavor();

        items.add(pasta);
        Console.displayMessage("\nYour pasta was added to your order.");
        Console.pressEnterToContinue();
    }

    public static void displayOrder() {

        for (Food food : items) {
            Console.displayMessage(food.getReceiptDetails());
        }

        Console.displayMessage("---------------------------------------");
        Console.displayMessage(
                Console.formatReceiptItem("Total Price:", getTotal()));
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
