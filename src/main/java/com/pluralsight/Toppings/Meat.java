package com.pluralsight.Toppings;
import com.pluralsight.Util.Console;
import java.util.ArrayList;
public class Meat extends Topping {

    public Meat(String name, boolean extra) {
        super(name, extra);
    }

    public static void selectMeats(ArrayList<Topping> toppings, String size) {

        int choice = -1;

        while (choice != 0) {

            Console.displayMeatMenu(size);

            choice = Console.promptForInt("Select your meat: ");

            switch (choice) {
                case 1:
                    toppings.add(new Meat("Pepperoni", isExtra(toppings, "Pepperoni")));
                    Console.displayMessage("Pepperoni was added.\n");
                    break;

                case 2:
                    toppings.add(new Meat("Sausage", isExtra(toppings, "Sausage")));
                    Console.displayMessage("Sausage was added.\n");
                    break;

                case 3:
                    toppings.add(new Meat("Bacon", isExtra(toppings, "Bacon")));
                    Console.displayMessage("Bacon was added.\n");
                    break;

                case 4:
                    toppings.add(new Meat("Chicken", isExtra(toppings, "Chicken")));
                    Console.displayMessage("Chicken was added.\n");
                    break;

                case 5:
                    toppings.add(new Meat("Ham", isExtra(toppings, "Ham")));
                    Console.displayMessage("Ham was added.\n");
                    break;

                case 6:
                    toppings.add(new Meat("Meatball", isExtra(toppings, "Meatball")));
                    Console.displayMessage("Meatball was added.\n");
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
                price = isExtra() ? 0.50 : 1.00;
                break;

            case "12 Inch":
                price = isExtra() ? 1.00 : 2.00;
                break;

            case "16 Inch":
                price = isExtra() ? 1.50 : 3.00;
                break;
        }

        return price;
    }
}