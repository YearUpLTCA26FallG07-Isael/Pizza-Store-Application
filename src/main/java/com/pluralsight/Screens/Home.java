package com.pluralsight.Screens;
import com.pluralsight.Util.Console;
public class Home {

    public static void display() {

        int choice = -1;

        while (choice != 0) {

            Console.displayMenu();

            choice = Console.promptForInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    newOrder();
                    break;

                case 0:
                    Console.displayMessage("Thank you for visiting!");
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.");
            }
        }
    }

    public static void newOrder() {
        Order.display();
    }
}