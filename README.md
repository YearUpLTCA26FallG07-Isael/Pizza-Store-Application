# 🍕 Slices of Brooklyn

## Project Overview

Slices of Brooklyn is a Java-based console application that allows customers to create and customize food orders. Customers can build their own pizzas, choose signature pizzas, and order drinks, garlic knots, and pasta.

The application automatically calculates prices based on the customer's selections and generates an itemized receipt when an order is confirmed.

This project demonstrates object-oriented programming, inheritance, polymorphism, abstraction, encapsulation, file handling, and user input validation.

## Features

### 🍕 Custom Pizza
- Three pizza sizes: 8", 12", and 16".
- Multiple crust options.
- Custom meat, cheese, regular topping, and sauce selections.
- Extra topping portions.
- Optional stuffed crust.
- Pricing based on pizza size and selected toppings.

### ⭐ Signature Pizzas
- Margherita Pizza.
- Veggie Pizza.
- Preselected ingredients.
- Customizable pizza sizes.
- Ability to add additional toppings.

### 🍝 Additional Food Items
- Pasta with three sizes and six flavors.
- Drinks with three sizes and multiple flavors.
- Garlic knots with customizable quantities.

### 🛒 Order Management
- Add multiple food items to an order.
- View the current order total.
- Cancel individual food selections.
- Cancel an entire order.
- Prevent checkout when the order is empty.
- Validate user input to prevent invalid input from crashing the application.

### 🧾 Receipt Generation
- Itemized receipts with individual prices.
- Formatted and aligned item descriptions.
- Automatic total price calculation.
- Receipts saved inside the `receipts` folder.
- Date and time-based filenames.

Receipt filename format: `yyyyMMdd-HHmmss.txt`

Example: `20261203-235858.txt`

## Application Menu

```text
========================================
               ORDER MENU
========================================
  [1] Add Pizza
  [2] Add Drink
  [3] Add Garlic Knots
  [4] Add Pasta
----------------------------------------
  [5] Checkout
  [0] Cancel Order
----------------------------------------
  Items in order: 0
  Current total: $0.00
========================================
Enter your choice:
```

## Pizza Pricing

| Item | 8 Inch | 12 Inch | 16 Inch |
|---|---:|---:|---:|
| Base Pizza | $8.50 | $12.00 | $16.50 |
| Meat | $1.00 | $2.00 | $3.00 |
| Extra Meat | $0.50 | $1.00 | $1.50 |
| Cheese | $0.75 | $1.50 | $2.25 |
| Extra Cheese | $0.30 | $0.60 | $0.90 |
| Regular Toppings | Included | Included | Included |
| Sauces | Included | Included | Included |

## Additional Food Pricing

| Item | Small | Medium | Large |
|---|---:|---:|---:|
| Drinks | $2.00 | $2.50 | $3.00 |
| Pasta | $7.50 | $10.50 | $13.50 |

Garlic knots cost $1.50 each.

## Example Receipt

```text
========== SLICES OF BROOKLYN ==========
Date: 12/03/2026 11:58:58 PM
=======================================
12 Inch Margherita Pizza         $12.00
  Crust: Regular Crust
  Mozzarella                      $1.50
  Tomatoes                        $0.00
  Basil                           $0.00
  Marinara                        $0.00
  Olive Oil                       $0.00
  Stuffed Crust: No
Medium Coca-Cola                  $2.50
Garlic Knots: 4 x $1.50            $6.00
Small Alfredo Pasta               $7.50
=======================================
Total Price:                     $29.50
Thank you for your order!
```

## Project Structure

```text
com.pluralsight
│
├── Food
│   ├── Drink.java
│   ├── Food.java
│   ├── GarlicKnots.java
│   ├── Pasta.java
│   └── Pizza.java
│
├── Screens
│   ├── Checkout.java
│   ├── Menu.java
│   └── Order.java
│
├── SignaturePizzas
│   ├── Margherita.java
│   └── Veggie.java
│
├── Toppings
│   ├── Cheese.java
│   ├── Meat.java
│   ├── RegularTopping.java
│   ├── Sauce.java
│   └── Topping.java
│
├── Util
│   └── Console.java
│
└── Main.java
```

## Class Responsibilities

| Class | Responsibility |
|---|---|
| Main | Starts the application. |
| Menu | Handles the main menu and starts new orders. |
| Order | Manages food items and calculates the order total. |
| Checkout | Confirms orders and generates receipt files. |
| Food | Abstract parent class for all food items. |
| Pizza | Manages pizza customization and pricing. |
| Drink | Handles drink size, flavor, and pricing. |
| GarlicKnots | Handles garlic knot quantities and pricing. |
| Pasta | Handles pasta sizes, flavors, and pricing. |
| Margherita | Provides a signature Margherita pizza template. |
| Veggie | Provides a signature Veggie pizza template. |
| Topping | Abstract parent class for all toppings and extra portion detection. |
| Meat | Handles meat selection and pricing. |
| Cheese | Handles cheese selection and pricing. |
| RegularTopping | Handles regular topping selection and pricing. |
| Sauce | Handles sauce selection and pricing. |
| Console | Handles menu displays, user input, and receipt formatting. |

## Object-Oriented Programming Concepts

### Encapsulation

Private instance variables are used to protect object data. Getters and setters provide controlled access to these variables.

### Inheritance

The Pizza, Drink, Pasta, and GarlicKnots classes inherit from the abstract Food class.

The Meat, Cheese, RegularTopping, and Sauce classes inherit from the abstract Topping class.

The Margherita and Veggie classes inherit from the Pizza class.

### Polymorphism

Each food class implements its own `getPrice()` and `getReceiptDetails()` methods. This allows different food objects to be stored inside the same ArrayList and processed using the same methods.

### Abstraction

The Food and Topping abstract classes define common methods that their child classes must implement.

### Composition

Each pizza contains a collection of topping objects, while each order contains a collection of food objects.

### Separation of Responsibilities

Each topping class handles its own selection methods and pricing. Each food class generates its own receipt details, while the Checkout class combines those details and saves the completed receipt.

This reduces duplicate code and makes the application easier to maintain.

## Interesting Piece of Code

One of my favorite parts of this project is how the pizza calculates the price of its toppings.

```java
for (Topping topping : toppings) {
    price += topping.getPrice(size);
}
```

Instead of calculating every topping price inside the Pizza class, each topping class handles its own pricing. This demonstrates polymorphism and keeps the code organized.

Another example is how the application calculates the entire order total.

```java
public static double getTotal() {

    double total = 0;

    for (Food food : items) {
        total += food.getPrice();
    }

    return total;
}
```

This allows additional food classes to be created without changing the order total calculation.

## Technologies Used

- Java
- IntelliJ IDEA
- Maven
- Git
- GitHub
- Java Collections
- Java File I/O
- Java Date and Time API

## How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Make sure a Java Development Kit (JDK) is installed.
4. Open the `Main.java` class.
5. Run the application.
6. Follow the on-screen instructions to create an order.
7. Confirm the order to generate a receipt.

## UML Class Diagram

The UML class diagram is provided separately and demonstrates the application's class relationships, inheritance, attributes, and methods.

## Future Improvements

- Add more signature pizzas.
- Allow customers to remove toppings from signature pizzas.
- Allow customers to remove individual items from an order.
- Add desserts and additional side options.
- Implement discounts and promotional codes.
- Add sales tax calculations.
- Develop a graphical user interface.

## What I Learned

Throughout this capstone project, I improved my understanding of object-oriented programming and how different classes work together to build a complete application.

I learned how to organize a larger project into separate packages, use inheritance and polymorphism to reduce duplicate code, validate user input, and generate receipt files.

I also improved my problem-solving and debugging skills by identifying errors and finding better ways to organize my code. This project helped me understand the importance of creating reusable methods and giving each class its own responsibility.

---

**Thank you for visiting Slices of Brooklyn!** 🍕

*Your slice. Your way.*
