package com.pluralsight.Screens;
import com.pluralsight.Food.Food;
import com.pluralsight.Util.Console;
import java.io.File;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class Checkout {

    public static void display() {

        int choice = -1;

        while (choice != 0 && choice != 1) {

            Console.displayCheckoutMenu();

            choice = Console.promptForInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    confirmOrder();
                    break;

                case 0:
                    cancelOrder();
                    break;

                default:
                    Console.displayMessage("Invalid option. Try again.\n");
            }
        }
    }

    public static void confirmOrder() {

        if (createReceipt()) {
            Order.getItems().clear();
            Console.displayMessage("Order confirmed. Thank you!\n");
            Console.pressEnterToContinue();
        }
    }

    public static void cancelOrder() {
        Order.getItems().clear();
        Console.displayMessage("Order was canceled.\n");
        Console.pressEnterToContinue();
    }

    public static boolean createReceipt() {

        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter fileFormatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        DateTimeFormatter receiptFormatter =
                DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a");

        String fileName = "receipts/" + now.format(fileFormatter) + ".txt";

        File folder = new File("receipts");
        folder.mkdirs();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            writer.write("========== SLICE OF BROOKLYN ==========\n");
            writer.write("Date: " + now.format(receiptFormatter) + "\n");
            writer.write("=======================================\n");

            for (Food food : Order.getItems()) {
                writer.write(food.getReceiptDetails());
                writer.newLine();
            }

            writer.write("=======================================\n");
            writer.write(Console.formatReceiptItem("Total Price:", Order.getTotal()));
            writer.newLine();
            writer.write("Thank you for your order!");

        } catch (IOException e) {
            Console.displayMessage("Error creating receipt.\n");
            return false;
        }

        Console.displayMessage("Receipt saved successfully.\n");
        return true;
    }
}
