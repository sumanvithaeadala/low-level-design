package org.BehaviouralPatterns.StatePattern.WithStatepattern;

// Context class
public class DirectionService {

    private TransportationMode transportationMode;

    DirectionService(TransportationMode transportationMode) {
        this.transportationMode = transportationMode;
    }

    public void setTransportationMode(TransportationMode transportationMode) {
        this.transportationMode = transportationMode;
    }

    public int getETA() {
        return transportationMode.calculateETA();
    }

    public String getDirection() {
        return transportationMode.getDirection();
    }
}
