package com.pluralsight;

import java.util.ArrayList;

public class Order {

    private ArrayList<Food> items = new ArrayList<>();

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
    }

    public static void addDrink() {

    }

    public static void addGarlicKnots() {

    }

    public void displayOrder() {

    }

    public static void checkout() {

    }

    public static void cancelOrder() {

    }

    public double getTotal() {
        return 0;
    }
}
