package com.pluralsight.Toppings;


public class Cheese extends Topping {

    public Cheese(String name, boolean extra) {
        super(name, extra);
    }

    public double getPrice(String size) {

        double price = 0;

        switch (size) {
            case "8 Inch":
                price = isExtra() ? 0.30 : 0.75;
                break;

            case "12 Inch":
                price = isExtra() ? 0.60 : 1.50;
                break;

            case "16 Inch":
                price = isExtra() ? 0.90 : 2.25;
                break;
        }

        return price;
    }
}
