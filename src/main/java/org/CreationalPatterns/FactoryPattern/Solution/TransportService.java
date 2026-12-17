package org.CreationalPatterns.FactoryPattern.Solution;

public class TransportService {

    public static void main(String[] args) {

        Transport vehicle = TransportFactory.getTransport("car");
        vehicle.deliver();

        vehicle = TransportFactory.getTransport("bus");
        vehicle.deliver();

    }
}
