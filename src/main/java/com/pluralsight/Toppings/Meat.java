package com.pluralsight.Toppings;

public class Meat extends Topping {

    public Meat(String name, boolean extra) {
        super(name, extra);
    }

    public double getPrice(String size) {

        double price = 0;

        switch (size) {
            case "8 Inch":
                price = isExtra() ? 0.50 : 1.00;
                break;

            case "12 Inch":
                price = isExtra() ? 1.00 : 2.00;
                break;

            case "16 Inch":
                price = isExtra() ? 1.50 : 3.00;
                break;
        }

        return price;
    }
}