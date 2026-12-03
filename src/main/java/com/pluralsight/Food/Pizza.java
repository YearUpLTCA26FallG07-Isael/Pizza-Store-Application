package com.pluralsight.Food;
import com.pluralsight.Util.Console;
import java.util.ArrayList;

public class Pizza extends Food {

    private String crust;
    private String size;
    private boolean stuffedCrust = false;

    private ArrayList<String> meats = new ArrayList<>();
    private ArrayList<String> cheeses = new ArrayList<>();
    private ArrayList<String> otherToppings = new ArrayList<>();
    private ArrayList<String> sauces = new ArrayList<>();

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

        int choice = -1;

        while (choice != 0) {

            Console.displayCheeseMenu(size);

            choice = Console.promptForInt("Select your cheese: ");

            switch (choice) {
                case 1:
                    cheeses.add("Mozzarella");
                    break;

                case 2:
                    cheeses.add("Cheddar");
                    break;

                case 3:
                    cheeses.add("Parmesan");
                    break;

                case 4:
                    cheeses.add("Provolone");
                    break;

                case 5:
                    cheeses.add("Ricotta");
                    break;

                case 0:
                    Console.displayMessage("Selected cheeses: " + cheeses + "\n");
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
                    otherToppings.add("Mushrooms");
                    break;

                case 2:
                    otherToppings.add("Onions");
                    break;

                case 3:
                    otherToppings.add("Green Peppers");
                    break;

                case 4:
                    otherToppings.add("Black Olives");
                    break;

                case 5:
                    otherToppings.add("Pineapple");
                    break;

                case 6:
                    otherToppings.add("Spinach");
                    break;

                case 7:
                    otherToppings.add("Jalapenos");
                    break;

                case 0:
                    Console.displayMessage("Selected toppings: " + otherToppings + "\n");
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
                    sauces.add("Tomato Sauce");
                    break;

                case 2:
                    sauces.add("BBQ Sauce");
                    break;

                case 3:
                    sauces.add("Alfredo Sauce");
                    break;

                case 4:
                    sauces.add("Buffalo Sauce");
                    break;

                case 5:
                    sauces.add("Garlic Sauce");
                    break;

                case 6:
                    sauces.add("Pesto Sauce");
                    break;

                case 0:
                    Console.displayMessage("Selected sauces: " + sauces + "\n");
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
    @Override
    public double getPrice() {

        double price = 0;
        double meatPrice = 0;
        double extraMeatPrice = 0;
        double cheesePrice = 0;
        double extraCheesePrice = 0;

        switch (size) {
            case "8 Inch":
                price = 8.50;
                meatPrice = 1.00;
                extraMeatPrice = 0.50;
                cheesePrice = 0.75;
                extraCheesePrice = 0.30;
                break;

            case "12 Inch":
                price = 12.00;
                meatPrice = 2.00;
                extraMeatPrice = 1.00;
                cheesePrice = 1.50;
                extraCheesePrice = 0.60;
                break;

            case "16 Inch":
                price = 16.50;
                meatPrice = 3.00;
                extraMeatPrice = 1.50;
                cheesePrice = 2.25;
                extraCheesePrice = 0.90;
                break;
        }

        ArrayList<String> selectedMeats = new ArrayList<>();

        for (String meat : meats) {
            if (selectedMeats.contains(meat)) {
                price += extraMeatPrice;
            } else {
                price += meatPrice;
                selectedMeats.add(meat);
            }
        }

        ArrayList<String> selectedCheeses = new ArrayList<>();

        for (String cheese : cheeses) {
            if (selectedCheeses.contains(cheese)) {
                price += extraCheesePrice;
            } else {
                price += cheesePrice;
                selectedCheeses.add(cheese);
            }
        }

        return price;
    }
    @Override
    public String toString() {
        return "Pizza: " + size + "\n" +
                "Crust: " + crust + "\n" +
                "Meats: " + (meats.isEmpty() ? "None" : String.join(", ", meats)) + "\n" +
                "Cheeses: " + (cheeses.isEmpty() ? "None" : String.join(", ", cheeses)) + "\n" +
                "Toppings: " + (otherToppings.isEmpty() ? "None" : String.join(", ", otherToppings)) + "\n" +
                "Sauces: " + (sauces.isEmpty() ? "None" : String.join(", ", sauces)) + "\n" +
                "Stuffed Crust: " + (stuffedCrust ? "Yes" : "No");
    }
    @Override
    public String getReceiptDetails() {

        double basePrice = 0;
        double meatPrice = 0;
        double extraMeatPrice = 0;
        double cheesePrice = 0;
        double extraCheesePrice = 0;

        switch (size) {
            case "8 Inch":
                basePrice = 8.50;
                meatPrice = 1.00;
                extraMeatPrice = 0.50;
                cheesePrice = 0.75;
                extraCheesePrice = 0.30;
                break;

            case "12 Inch":
                basePrice = 12.00;
                meatPrice = 2.00;
                extraMeatPrice = 1.00;
                cheesePrice = 1.50;
                extraCheesePrice = 0.60;
                break;

            case "16 Inch":
                basePrice = 16.50;
                meatPrice = 3.00;
                extraMeatPrice = 1.50;
                cheesePrice = 2.25;
                extraCheesePrice = 0.90;
                break;
        }

        String receipt = String.format("Pizza: %s - $%.2f\n", size, basePrice);

        receipt += "Crust: " + crust + "\n";

        ArrayList<String> selectedMeats = new ArrayList<>();

        for (String meat : meats) {
            if (selectedMeats.contains(meat)) {
                receipt += String.format("Extra %s - $%.2f\n", meat, extraMeatPrice);
            } else {
                receipt += String.format("%s - $%.2f\n", meat, meatPrice);
                selectedMeats.add(meat);
            }
        }

        ArrayList<String> selectedCheeses = new ArrayList<>();

        for (String cheese : cheeses) {
            if (selectedCheeses.contains(cheese)) {
                receipt += String.format("Extra %s - $%.2f\n", cheese, extraCheesePrice);
            } else {
                receipt += String.format("%s - $%.2f\n", cheese, cheesePrice);
                selectedCheeses.add(cheese);
            }
        }

        for (String topping : otherToppings) {
            receipt += topping + " - Included\n";
        }

        for (String sauce : sauces) {
            receipt += sauce + " - Included\n";
        }

        receipt += "Stuffed Crust: " + (stuffedCrust ? "Yes" : "No");


        return receipt;
    }
}

