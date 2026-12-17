package org.BehaviouralPatterns.StatePattern.WithStatepattern;

public class Train implements TransportationMode{

    @Override
    public int calculateETA() {
        return 20;
    }

    @Override
    public String getDirection() {
        return "Train direction";
    }

}
