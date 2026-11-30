package com.pluralsight;

import java.util.Scanner;

public class Console {

    private static Scanner scanner = new Scanner(System.in);

    public static String promptForString(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    public static int promptForInt(String message) {
        System.out.print(message);
        return Integer.parseInt(scanner.nextLine());
    }

    public static double promptForDouble(String message) {
        System.out.print(message);
        return Double.parseDouble(scanner.nextLine());
    }

    public static boolean promptForYesNo(String message) {
        System.out.print(message + " (Y/N): ");
        return scanner.nextLine().equalsIgnoreCase("Y");
    }

    public static void pressEnterToContinue() {
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }
    public static void displayMenu() {
        System.out.println("============================");
        System.out.println("      PIZZA RESTAURANT");
        System.out.println("============================");
        System.out.println("[1] New Order");
        System.out.println("[0] Exit");
    }
    public static void displayMessage(String message) {
        System.out.println(message);
    }
    public static void displayOrderMenu() {
        System.out.println("============================");
        System.out.println("         ORDER MENU");
        System.out.println("============================");
        System.out.println("[1] Add Pizza");
        System.out.println("[2] Add Drink");
        System.out.println("[3] Add Garlic Knots");
        System.out.println("[4] Checkout");
        System.out.println("[0] Cancel Order");
    }
    public static void displayCrustMenu() {
        System.out.println("============================");
        System.out.println("       SELECT CRUST");
        System.out.println("============================");
        System.out.println("[1] Original Crust");
        System.out.println("[2] Thin Crust");
        System.out.println("[3] Thick Crust");
        System.out.println("[4] Gluten-Free Crust");
    }
    public static void displaySizeMenu() {
        System.out.println("============================");
        System.out.println("        SELECT SIZE");
        System.out.println("============================");
        System.out.println("[1] Small");
        System.out.println("[2] Medium");
        System.out.println("[3] Large");
        System.out.println("[4] Extra Large");
    }
    public static void displayMeatMenu() {
        System.out.println("============================");
        System.out.println("       SELECT MEATS");
        System.out.println("============================");
        System.out.println("[1] Pepperoni");
        System.out.println("[2] Sausage");
        System.out.println("[3] Bacon");
        System.out.println("[4] Chicken");
        System.out.println("[5] Ham");
        System.out.println("[0] Done");
    }
    public static void displayCheeseMenu() {
        System.out.println("============================");
        System.out.println("      SELECT CHEESES");
        System.out.println("============================");
        System.out.println("[1] Mozzarella");
        System.out.println("[2] Cheddar");
        System.out.println("[3] Parmesan");
        System.out.println("[4] Provolone");
        System.out.println("[5] Ricotta");
        System.out.println("[0] Done");
    }
}