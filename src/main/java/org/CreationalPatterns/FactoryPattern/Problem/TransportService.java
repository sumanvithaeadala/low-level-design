package org.CreationalPatterns.FactoryPattern.Problem;

public class TransportService {

    public static void main(String[] args) {

        Transport car = new Car();
        car.deliver();

        Transport bus = new Bus();
        bus.deliver();
    }
}
