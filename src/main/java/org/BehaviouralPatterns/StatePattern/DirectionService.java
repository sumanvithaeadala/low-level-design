package org.BehaviouralPatterns.StatePattern;

enum TransportationMode {
    CAR, BUS, TRAIN, BICYCLE, WALKING
}

public class DirectionService {

    private TransportationMode mode;

    public DirectionService(TransportationMode mode) {
        this.mode = mode;
    }

    public void setTransportationMode(TransportationMode mode) {
        this.mode = mode;
    }

    //Method to calculate ETA based on the current transportation mode
    public int getETA() {
        switch (mode) {
            case CAR:
                System.out.println("ETA for CAR is 30 minutes.");
                return 30; // ETA in minutes
            case BUS:
                System.out.println("ETA for BUS is 45 minutes.");
                return 45; // ETA in minutes
            case TRAIN:
                System.out.println("ETA for TRAIN is 20 minutes.");
                return 20; // ETA in minutes
            case BICYCLE:
                System.out.println("ETA for BICYCLE is 60 minutes.");
                return 60; // ETA in minutes
            case WALKING:
                System.out.println("ETA for WALKING is 120 minutes.");
                return 120; // ETA in minutes
            default:
                throw new IllegalArgumentException("Unknown transportation mode: " + mode);
        }
    }

        // method to get direction based on the current transportation mode
        public String getDirection() {
            switch (mode) {
                case CAR:
                    return "Take the highway and exit at Main Street.";
                case BUS:
                    return "Take the bus to Central Station and transfer to Line 2.";
                case TRAIN:
                    return "Take the train to Downtown Station.";
                case BICYCLE:
                    return "Follow the bike lane along River Road.";
                case WALKING:
                    return "Walk straight for 10 blocks and turn left at Elm Street.";
                default:
                    throw new IllegalArgumentException("Unknown transportation mode: " + mode);
            }
        }

}
