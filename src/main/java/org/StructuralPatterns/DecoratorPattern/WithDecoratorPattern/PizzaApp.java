package org.StructuralPatterns.DecoratorPattern.WithDecoratorPattern;

public class PizzaApp {

    public static void main(String[] args) {
        // we need to create cheese olive mushroom pizza

        Pizza basePizza = new BasicPizza();
        Pizza cheesePizza = new CheeseDecoractor(basePizza);
        Pizza cheeseOlivePizza = new OliveDecorator(cheesePizza);

        System.out.println("Description: " + cheeseOlivePizza.getDescription());
        System.out.println("Cost: " + cheeseOlivePizza.getCost());

        Pizza cheeseOliveMushroomPizza = new MushroomDecorator(cheeseOlivePizza);

        System.out.println("Description: " + cheeseOliveMushroomPizza.getDescription());
        System.out.println("Cost: " + cheeseOliveMushroomPizza.getCost());
    }
}
