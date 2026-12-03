package com.pluralsight.Food;
import com.pluralsight.Util.Console;

public class Drink extends Food {

    private String size;
    private String flavor;

    public boolean selectSize() {

        while (size == null) {

            Console.displayDrinkSizeMenu();

            int choice = Console.promptForInt("Select your drink size: ");

            switch (choice) {
                case 0:
                    Console.displayMessage("Drink was canceled.\n");
                    return false;

                case 1:
                    size = "Small";
                    break;

                case 2:
                    size = "Medium";
                    break;

                case 3:
                    size = "Large";
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.\n");
            }
        }

        Console.displayMessage("Selected size: " + size + "\n");
        return true;
    }

    public void selectFlavor() {

        while (flavor == null) {

            Console.displayDrinkFlavorMenu();

            int choice = Console.promptForInt("Select your drink flavor: ");

            switch (choice) {
                case 1:
                    flavor = "Coca-Cola";
                    break;

                case 2:
                    flavor = "Sprite";
                    break;

                case 3:
                    flavor = "Fanta";
                    break;

                case 4:
                    flavor = "Dr Pepper";
                    break;

                case 5:
                    flavor = "Lemonade";
                    break;

                case 6:
                    flavor = "Water";
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.\n");
            }
        }

        Console.displayMessage("Selected flavor: " + flavor + "\n");
    }

    public double getPrice() {

        double price = 0;

        switch (size) {
            case "Small":
                price = 2.00;
                break;

            case "Medium":
                price = 2.50;
                break;

            case "Large":
                price = 3.00;
                break;
        }

        return price;
    }
    public String toString() {
        return "Drink: " + flavor + "\n" +
                "Size: " + size;
    }
    public String getReceiptDetails() {

        return String.format("%s %s - $%.2f",
                size, flavor, getPrice());
    }
}
