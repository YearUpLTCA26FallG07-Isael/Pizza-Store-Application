package com.pluralsight.Toppings;
import com.pluralsight.Util.Console;
import java.util.ArrayList;

public class Cheese extends Topping {

    public Cheese(String name, boolean extra) {
        super(name, extra);
    }

    public static void selectCheeses(ArrayList<Topping> toppings, String size) {

        int choice = -1;

        while (choice != 0) {

            Console.displayCheeseMenu(size);

            choice = Console.promptForInt("Select your cheese: ");

            switch (choice) {
                case 1:
                    toppings.add(new Cheese("Mozzarella", isExtra(toppings, "Mozzarella")));
                    Console.displayMessage("Mozzarella was added.\n");
                    break;

                case 2:
                    toppings.add(new Cheese("Parmesan", isExtra(toppings, "Parmesan")));
                    Console.displayMessage("Parmesan was added.\n");
                    break;

                case 3:
                    toppings.add(new Cheese("Ricotta", isExtra(toppings, "Ricotta")));
                    Console.displayMessage("Ricotta was added.\n");
                    break;

                case 4:
                    toppings.add(new Cheese("Goat Cheese", isExtra(toppings, "Goat Cheese")));
                    Console.displayMessage("Goat Cheese was added.\n");
                    break;

                case 5:
                    toppings.add(new Cheese("Feta", isExtra(toppings, "Feta")));
                    Console.displayMessage("Feta was added.\n");
                    break;

                case 0:
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.\n");
            }
        }
    }

    public double getPrice(String size) {

        double price = 0;

        switch (size) {
            case "8 Inch":
                price = isExtra() ? 0.30 : 0.75;
                break;

            case "12 Inch":
                price = isExtra() ? 0.60 : 1.50;
                break;

            case "16 Inch":
                price = isExtra() ? 0.90 : 2.25;
                break;
        }

        return price;
    }
}
