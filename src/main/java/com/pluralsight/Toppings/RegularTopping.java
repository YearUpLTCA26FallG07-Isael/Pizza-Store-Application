package com.pluralsight.Toppings;

public class RegularTopping extends Topping {

    public RegularTopping(String name, boolean extra) {
        super(name, extra);
    }

    public double getPrice(String size) {
        return 0.00;
    }
}