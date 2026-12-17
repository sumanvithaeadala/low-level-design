package org.BehaviouralPatterns.StatePattern.WithStatepattern;

public class Car implements TransportationMode {

    @Override
    public int calculateETA() {
        return 10;
    }

    @Override
    public String getDirection() {
        return "Car direction";
    }
}
