package org.CreationalPatterns.FactoryPattern.Solution;

public class TransportFactory {


    public static Transport getTransport(String type) {
        if (type.equalsIgnoreCase("car")) {
            return new Car();
        } else if (type.equalsIgnoreCase("bus")) {
            return new Bus();
        } else if(type.equalsIgnoreCase("bike")) {
            return new Bike();
        }
        throw new IllegalArgumentException("Unknown transport type: " + type);
    }


}
