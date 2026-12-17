package org.BehaviouralPatterns.StatePattern.WithStatepattern;

public class Tester {

    public static void main(String[] args) {
        DirectionService directionService = new DirectionService(new Bicycle());

        System.out.println("ETA : " + directionService.getETA());
        System.out.println("Direction : " + directionService.getDirection());

        directionService.setTransportationMode(new Car());
        System.out.println("ETA : " + directionService.getETA());
        System.out.println("Direction : " + directionService.getDirection());

        directionService.setTransportationMode(new Train());
        System.out.println("ETA : " + directionService.getETA());
        System.out.println("Direction : " + directionService.getDirection());
    }
}
