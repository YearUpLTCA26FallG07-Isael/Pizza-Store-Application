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

        Console.displayMessage("Selected crust: " + crust);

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

        Console.displayMessage("Selected size: " + size);
    }

    public void selectMeats() {
        Meat.selectMeats(toppings, size);
    }

    public void selectCheeses() {
        Cheese.selectCheeses(toppings, size);
    }

    public void selectOtherToppings() {
        RegularTopping.selectOtherToppings(toppings);
    }

    public void selectSauces() {
        Sauce.selectSauces(toppings);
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

