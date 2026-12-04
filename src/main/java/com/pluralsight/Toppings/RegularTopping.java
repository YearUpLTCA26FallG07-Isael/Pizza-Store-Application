package com.pluralsight.Toppings;
import com.pluralsight.Util.Console;
import java.util.ArrayList;
public class RegularTopping extends Topping {

    public RegularTopping(String name, boolean extra) {
        super(name, extra);
    }

    public static void selectOtherToppings(ArrayList<Topping> toppings) {

        int choice = -1;

        while (choice != 0) {

            Console.displayOtherToppingsMenu();

            choice = Console.promptForInt("Select your topping: ");

            switch (choice) {
                case 1:
                    toppings.add(new RegularTopping("Onions", isExtra(toppings, "Onions")));
                    Console.displayMessage("Onions were added.\n");
                    break;

                case 2:
                    toppings.add(new RegularTopping("Mushrooms", isExtra(toppings, "Mushrooms")));
                    Console.displayMessage("Mushrooms were added.\n");
                    break;

                case 3:
                    toppings.add(new RegularTopping("Bell Peppers", isExtra(toppings, "Bell Peppers")));
                    Console.displayMessage("Bell Peppers were added.\n");
                    break;

                case 4:
                    toppings.add(new RegularTopping("Olives", isExtra(toppings, "Olives")));
                    Console.displayMessage("Olives were added.\n");
                    break;

                case 5:
                    toppings.add(new RegularTopping("Tomatoes", isExtra(toppings, "Tomatoes")));
                    Console.displayMessage("Tomatoes were added.\n");
                    break;

                case 6:
                    toppings.add(new RegularTopping("Spinach", isExtra(toppings, "Spinach")));
                    Console.displayMessage("Spinach was added.\n");
                    break;

                case 7:
                    toppings.add(new RegularTopping("Basil", isExtra(toppings, "Basil")));
                    Console.displayMessage("Basil was added.\n");
                    break;

                case 8:
                    toppings.add(new RegularTopping("Pineapple", isExtra(toppings, "Pineapple")));
                    Console.displayMessage("Pineapple was added.\n");
                    break;

                case 9:
                    toppings.add(new RegularTopping("Anchovies", isExtra(toppings, "Anchovies")));
                    Console.displayMessage("Anchovies were added.\n");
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