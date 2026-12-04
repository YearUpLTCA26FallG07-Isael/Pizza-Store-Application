package com.pluralsight.SignaturePizzas;

import com.pluralsight.Food.Pizza;
import com.pluralsight.Toppings.*;

public class Veggie extends Pizza {

    public Veggie() {
        setCrust("Regular Crust");

        addTopping(new RegularTopping("Bell Peppers", false));
        addTopping(new RegularTopping("Spinach", false));
        addTopping(new RegularTopping("Olives", false));
        addTopping(new RegularTopping("Onions", false));
        addTopping(new Sauce("Marinara", false));
        addTopping(new Cheese("Mozzarella", false));
    }
}
