package org.BehaviouralPatterns.StatePattern;

public class WithoutStatePattern {

    public static void main(String[] args) {
        DirectionService directionService = new DirectionService(TransportationMode.TRAIN);

        System.out.println("ETA : " + directionService.getETA());
        System.out.println("Direction : " + directionService.getDirection());

        directionService.setTransportationMode(TransportationMode.BUS);
        System.out.println("ETA : " + directionService.getETA());
        System.out.println("Direction : " + directionService.getDirection());

    }
}
