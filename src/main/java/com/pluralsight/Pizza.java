package com.pluralsight;

import java.util.ArrayList;

public class Pizza extends Food {

    private String crust;
    private String size;
    private boolean stuffedCrust;

    private ArrayList<String> meats;
    private ArrayList<String> cheeses;
    private ArrayList<String> otherToppings;
    private ArrayList<String> sauces;

    public void selectCrust() {

        while (crust == null) {

            Console.displayCrustMenu();

            int choice = Console.promptForInt("Select your crust: ");

            switch (choice) {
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
    }

    public void selectSize() {

        while (size == null) {

            Console.displaySizeMenu();

            int choice = Console.promptForInt("Select your pizza size: ");

            switch (choice) {
                case 1:
                    size = "Small";
                    break;

                case 2:
                    size = "Medium";
                    break;

                case 3:
                    size = "Large";
                    break;

                case 4:
                    size = "Extra Large";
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

            Console.displayMeatMenu();

            choice = Console.promptForInt("Select your meat: ");

            switch (choice) {
                case 1:
                    meats.add("Pepperoni");
                    break;

                case 2:
                    meats.add("Sausage");
                    break;

                case 3:
                    meats.add("Bacon");
                    break;

                case 4:
                    meats.add("Chicken");
                    break;

                case 5:
                    meats.add("Ham");
                    break;

                case 0:
                    Console.displayMessage("Selected meats: " + meats + "\n");
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.\n");
            }
        }
    }

    public void selectCheeses() {

    }

    public void selectOtherToppings() {

    }

    public void selectSauces() {

    }

    public void selectStuffedCrust() {

    }

    @Override
    public double getPrice() {
        return 0;
    }
}
