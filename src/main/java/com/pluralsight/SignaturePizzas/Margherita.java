package com.pluralsight.SignaturePizzas;

import com.pluralsight.Food.Pizza;
import com.pluralsight.Toppings.*;

public class Margherita extends Pizza {

    public Margherita() {
        setCrust("Regular Crust");

        addTopping(new Cheese("Mozzarella", false));
        addTopping(new RegularTopping("Tomatoes", false));
        addTopping(new RegularTopping("Basil", false));
        addTopping(new Sauce("Marinara", false));
        addTopping(new Sauce("Olive Oil", false));
    }
}