package org.CreationalPatterns.BuilderPattern.Problem;

public class WithoutBuilderPattern {

    public static void main(String[] args) {
        House house1 = new House("Concrete");
        House house2 = new House("Concrete", "Wood", "Tiles", true, false, true);

        //Constructor explosion --> too many constructors
        // Difficult to maintain and understand code

        System.out.println(house1);
    }
}
