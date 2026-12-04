package com.pluralsight.Toppings;
import com.pluralsight.Util.Console;
import java.util.ArrayList;
public class Sauce extends Topping {

    public Sauce(String name, boolean extra) {
        super(name, extra);
    }

    public static void selectSauces(ArrayList<Topping> toppings) {

        int choice = -1;

        while (choice != 0) {

            Console.displaySauceMenu();

            choice = Console.promptForInt("Select your sauce: ");

            switch (choice) {
                case 1:
                    toppings.add(new Sauce("Marinara", isExtra(toppings, "Marinara")));
                    Console.displayMessage("Marinara was added.\n");
                    break;

                case 2:
                    toppings.add(new Sauce("Alfredo", isExtra(toppings, "Alfredo")));
                    Console.displayMessage("Alfredo was added.\n");
                    break;

                case 3:
                    toppings.add(new Sauce("Pesto", isExtra(toppings, "Pesto")));
                    Console.displayMessage("Pesto was added.\n");
                    break;

                case 4:
                    toppings.add(new Sauce("BBQ", isExtra(toppings, "BBQ")));
                    Console.displayMessage("BBQ was added.\n");
                    break;

                case 5:
                    toppings.add(new Sauce("Buffalo", isExtra(toppings, "Buffalo")));
                    Console.displayMessage("Buffalo was added.\n");
                    break;

                case 6:
                    toppings.add(new Sauce("Olive Oil", isExtra(toppings, "Olive Oil")));
                    Console.displayMessage("Olive Oil was added.\n");
                    break;

                case 0:
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.\n");
            }
        }
    }

    public double getPrice(String size) {
        return 0.00;
    }
}