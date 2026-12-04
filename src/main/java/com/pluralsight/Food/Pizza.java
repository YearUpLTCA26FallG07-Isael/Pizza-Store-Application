package com.pluralsight.Food;
import com.pluralsight.Util.Console;
import com.pluralsight.Toppings.*;
import java.util.ArrayList;

public class Pizza extends Food {

    private String crust;
    private String size;
    private boolean stuffedCrust = false;

    private ArrayList<Topping> toppings = new ArrayList<>();

    public boolean selectCrust() {

        while (crust == null) {

            Console.displayCrustMenu();

            int choice = Console.promptForInt("Select your crust: ");

            switch (choice) {
                case 0:
                    Console.displayMessage("Pizza was canceled.\n");
                    return false;
                case 1:
                    crust = "Original Crust";
                    break;

                case 2:
                    crust = "Thin Crust";
                    break;

                case 3:
                    crust = "Thick Crust";
                    break;

                case 4:
                    crust = "Gluten-Free Crust";
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.\n");
            }
        }

        Console.displayMessage("Selected crust: " + crust + "\n");

        return true;
    }

    public void selectSize() {

        while (size == null) {

            Console.displaySizeMenu();

            int choice = Console.promptForInt("Select your pizza size: ");

            switch (choice) {
                case 1:
                    size = "8 Inch";
                    break;

                case 2:
                    size = "12 Inch";
                    break;

                case 3:
                    size = "16 Inch";
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.\n");
            }
        }

        Console.displayMessage("Selected size: " + size + "\n");
    }

    public void selectMeats() {

        int choice = -1;

        while (choice != 0) {

            Console.displayMeatMenu(size);

            choice = Console.promptForInt("Select your meat: ");

            switch (choice) {
                case 1:
                    toppings.add(new Meat("Pepperoni", isExtra("Pepperoni")));
                    Console.displayMessage("Pepperoni was added.\n");
                    break;

                case 2:
                    toppings.add(new Meat("Sausage", isExtra("Sausage")));
                    Console.displayMessage("Sausage was added.\n");
                    break;

                case 3:
                    toppings.add(new Meat("Bacon", isExtra("Bacon")));
                    Console.displayMessage("Bacon was added.\n");
                    break;

                case 4:
                    toppings.add(new Meat("Chicken", isExtra("Chicken")));
                    Console.displayMessage("Chicken was added.\n");
                    break;

                case 5:
                    toppings.add(new Meat("Ham", isExtra("Ham")));
                    Console.displayMessage("Ham was added.\n");
                    break;

                case 6:
                    toppings.add(new Meat("Meatball", isExtra("Meatball")));
                    Console.displayMessage("Meatball was added.\n");
                    break;

                case 0:
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.\n");
            }
        }
    }

    public void selectCheeses() {

        int choice = -1;

        while (choice != 0) {

            Console.displayCheeseMenu(size);

            choice = Console.promptForInt("Select your cheese: ");

            switch (choice) {
                case 1:
                    toppings.add(new Cheese("Mozzarella", isExtra("Mozzarella")));
                    Console.displayMessage("Mozzarella was added.\n");
                    break;

                case 2:
                    toppings.add(new Cheese("Parmesan", isExtra("Parmesan")));
                    Console.displayMessage("Parmesan was added.\n");
                    break;

                case 3:
                    toppings.add(new Cheese("Ricotta", isExtra("Ricotta")));
                    Console.displayMessage("Ricotta was added.\n");
                    break;

                case 4:
                    toppings.add(new Cheese("Goat Cheese", isExtra("Goat Cheese")));
                    Console.displayMessage("Goat Cheese was added.\n");
                    break;

                case 5:
                    toppings.add(new Cheese("Feta", isExtra("Feta")));
                    Console.displayMessage("Feta was added.\n");
                    break;

                case 0:
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.\n");
            }
        }
    }

    public void selectOtherToppings() {

        int choice = -1;

        while (choice != 0) {

            Console.displayOtherToppingsMenu();

            choice = Console.promptForInt("Select your topping: ");

            switch (choice) {
                case 1:
                    toppings.add(new RegularTopping("Onions", isExtra("Onions")));
                    Console.displayMessage("Onions were added.\n");
                    break;

                case 2:
                    toppings.add(new RegularTopping("Mushrooms", isExtra("Mushrooms")));
                    Console.displayMessage("Mushrooms were added.\n");
                    break;

                case 3:
                    toppings.add(new RegularTopping("Bell Peppers", isExtra("Bell Peppers")));
                    Console.displayMessage("Bell Peppers were added.\n");
                    break;

                case 4:
                    toppings.add(new RegularTopping("Olives", isExtra("Olives")));
                    Console.displayMessage("Olives were added.\n");
                    break;

                case 5:
                    toppings.add(new RegularTopping("Tomatoes", isExtra("Tomatoes")));
                    Console.displayMessage("Tomatoes were added.\n");
                    break;

                case 6:
                    toppings.add(new RegularTopping("Spinach", isExtra("Spinach")));
                    Console.displayMessage("Spinach was added.\n");
                    break;

                case 7:
                    toppings.add(new RegularTopping("Basil", isExtra("Basil")));
                    Console.displayMessage("Basil was added.\n");
                    break;

                case 8:
                    toppings.add(new RegularTopping("Pineapple", isExtra("Pineapple")));
                    Console.displayMessage("Pineapple was added.\n");
                    break;

                case 9:
                    toppings.add(new RegularTopping("Anchovies", isExtra("Anchovies")));
                    Console.displayMessage("Anchovies were added.\n");
                    break;

                case 0:
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.\n");
            }
        }
    }

    public void selectSauces() {

        int choice = -1;

        while (choice != 0) {

            Console.displaySauceMenu();

            choice = Console.promptForInt("Select your sauce: ");

            switch (choice) {
                case 1:
                    toppings.add(new Sauce("Marinara", isExtra("Marinara")));
                    Console.displayMessage("Marinara was added.\n");
                    break;

                case 2:
                    toppings.add(new Sauce("Alfredo", isExtra("Alfredo")));
                    Console.displayMessage("Alfredo was added.\n");
                    break;

                case 3:
                    toppings.add(new Sauce("Pesto", isExtra("Pesto")));
                    Console.displayMessage("Pesto was added.\n");
                    break;

                case 4:
                    toppings.add(new Sauce("BBQ", isExtra("BBQ")));
                    Console.displayMessage("BBQ was added.\n");
                    break;

                case 5:
                    toppings.add(new Sauce("Buffalo", isExtra("Buffalo")));
                    Console.displayMessage("Buffalo was added.\n");
                    break;

                case 6:
                    toppings.add(new Sauce("Olive Oil", isExtra("Olive Oil")));
                    Console.displayMessage("Olive Oil was added.\n");
                    break;

                case 0:
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.\n");
            }
        }
    }

    public void selectStuffedCrust() {

        int choice = -1;

        while (choice != 0 && choice != 1) {

            Console.displayStuffedCrustMenu();

            choice = Console.promptForInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    stuffedCrust = true;
                    Console.displayMessage("Stuffed crust added.\n");
                    break;

                case 0:
                    stuffedCrust = false;
                    Console.displayMessage("No stuffed crust selected.\n");
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.\n");
            }
        }
    }

    public double getPrice() {

        double price = 0;

        switch (size) {
            case "8 Inch":
                price = 8.50;
                break;

            case "12 Inch":
                price = 12.00;
                break;

            case "16 Inch":
                price = 16.50;
                break;
        }

        for (Topping topping : toppings) {
            price += topping.getPrice(size);
        }

        return price;
    }

    public String toString() {

        String details = "Pizza: " + size + "\n";
        details += "Crust: " + crust + "\n";

        details += "Toppings:\n";

        if (toppings.isEmpty()) {
            details += "  None\n";
        }

        for (Topping topping : toppings) {

            if (topping.isExtra()) {
                details += "  Extra " + topping.getName() + "\n";
            } else {
                details += "  " + topping.getName() + "\n";
            }
        }

        details += "Stuffed Crust: " + (stuffedCrust ? "Yes" : "No");

        return details;
    }

    public String getReceiptDetails() {

        double basePrice = 0;

        switch (size) {
            case "8 Inch":
                basePrice = 8.50;
                break;

            case "12 Inch":
                basePrice = 12.00;
                break;

            case "16 Inch":
                basePrice = 16.50;
                break;
        }

        String receipt = Console.formatReceiptItem(size + " Pizza", basePrice) + "\n";

        receipt += "  Crust: " + crust + "\n";

        if (toppings.isEmpty()) {
            receipt += "  Toppings: None\n";
        }

        for (Topping topping : toppings) {

            String name = topping.getName();

            if (topping.isExtra()) {
                name = "Extra " + name;
            }

            receipt += Console.formatReceiptItem(
                    "  " + name, topping.getPrice(size)) + "\n";
        }

        receipt += "  Stuffed Crust: " + (stuffedCrust ? "Yes" : "No");

        return receipt;
    }

    public boolean isExtra(String name) {

        for (Topping topping : toppings) {
            if (topping.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }

        return false;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void setCrust(String crust) {
        this.crust = crust;
    }

    public void addToppings() {

        int choice = -1;

        while (choice != 0) {

            Console.displayAddToppingsMenu();

            choice = Console.promptForInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    selectMeats();
                    break;

                case 2:
                    selectCheeses();
                    break;

                case 3:
                    selectOtherToppings();
                    break;

                case 4:
                    selectSauces();
                    break;

                case 0:
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.");
                    Console.pressEnterToContinue();
            }
        }
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }
}

