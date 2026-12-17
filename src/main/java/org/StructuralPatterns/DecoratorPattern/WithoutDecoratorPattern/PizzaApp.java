package org.StructuralPatterns.DecoratorPattern.WithoutDecoratorPattern;

public class PizzaApp {

    public static void main(String[] args) {
        Pizza pizza = new CheeseOlivePizza();
        System.out.println("Description: " + pizza.getDescription());
        System.out.println("Cost: " + pizza.getCost());

        // may leads to class explosion if we have many combinations of toppings
        // scalability issue, maintenance issue, code duplication, we need to test all combinations of toppings
    }
}
