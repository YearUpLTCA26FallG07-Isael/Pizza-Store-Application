package com.pluralsight.Toppings;
import java.util.ArrayList;

public abstract class Topping {

    private String name;
    private boolean extra;

    public Topping(String name, boolean extra) {
        this.name = name;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public boolean isExtra() {
        return extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    public static boolean isExtra(ArrayList<Topping> toppings, String name) {

        for (Topping topping : toppings) {
            if (topping.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }

        return false;
    }

    public abstract double getPrice(String size);
}
