package org.BehaviouralPatterns.StatePattern.WithStatepattern;

public class Bicycle implements TransportationMode {

    @Override
    public int calculateETA() {
        return 15;
    }

    @Override
    public String getDirection() {
        return "Bicycle direction";
    }
}
