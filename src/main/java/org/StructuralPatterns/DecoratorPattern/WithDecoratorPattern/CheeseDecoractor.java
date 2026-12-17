package org.StructuralPatterns.DecoratorPattern.WithDecoratorPattern;

public class CheeseDecoractor extends PizzaDecorator {

    public CheeseDecoractor(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Cheese";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 1.5;
    }
}
