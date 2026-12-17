package org.BehaviouralPatterns.StatePattern.WithStatepattern;

public class Wlaking implements TransportationMode {

    @Override
    public int calculateETA() {
        return 30;
    }

    @Override
    public String getDirection() {
        return "Walking direction";
    }
}
