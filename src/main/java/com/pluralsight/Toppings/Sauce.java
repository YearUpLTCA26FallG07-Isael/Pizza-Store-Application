package com.pluralsight.Toppings;

public class Sauce extends Topping {

    public Sauce(String name, boolean extra) {
        super(name, extra);
    }

    public double getPrice(String size) {
        return 0.00;
    }
}