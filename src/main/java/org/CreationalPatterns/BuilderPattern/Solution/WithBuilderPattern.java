package org.CreationalPatterns.BuilderPattern.Solution;

import org.CreationalPatterns.BuilderPattern.Solution.House;

public class WithBuilderPattern {

    public static void main(String[] args) {

        House house = new House.HouseBuilder("Concrete", "Wood", "Tiles")
                .setHasGarage(true)
                .setHasSwimmingPool(true)
                .setHasGarden(true)
                .build();
        System.out.println(house);
    }
}
