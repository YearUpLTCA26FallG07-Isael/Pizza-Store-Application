package com.pluralsight.Food;

import com.pluralsight.Util.Console;

public class Pasta extends Food {

    private String size;
    private String flavor;

    public boolean selectSize() {

        while (size == null) {

            Console.displayPastaSizeMenu();

            int choice = Console.promptForInt("Select your pasta size: ");

            switch (choice) {
                case 0:
                    Console.displayMessage("Pasta was canceled.\n");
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

        Console.displayMessage(size + " pasta was selected.\n");
        return true;
    }

    public void selectFlavor() {

        while (flavor == null) {

            Console.displayPastaFlavorMenu();

            int choice = Console.promptForInt("Select your pasta flavor: ");

            switch (choice) {
                case 1:
                    flavor = "Marinara";
                    break;

                case 2:
                    flavor = "Alfredo";
                    break;

                case 3:
                    flavor = "Pesto";
                    break;

                case 4:
                    flavor = "Meat Sauce";
                    break;

                case 5:
                    flavor = "Vodka Sauce";
                    break;

                case 6:
                    flavor = "Garlic and Olive Oil";
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.\n");
            }
        }

        Console.displayMessage(flavor + " pasta was added.\n");
    }

    public double getPrice() {

        double price = 0;

        switch (size) {
            case "Small":
                price = 7.50;
                break;

            case "Medium":
                price = 10.50;
                break;

            case "Large":
                price = 13.50;
                break;
        }

        return price;
    }

    public String toString() {
        return "Pasta: " + size + "\n" +
                "Flavor: " + flavor;
    }

    public String getReceiptDetails() {
        return Console.formatReceiptItem(
                size + " " + flavor + " Pasta",
                getPrice());
    }
}