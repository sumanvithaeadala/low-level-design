package org.BehaviouralPatterns.ObserverPattern.Before;

public class WithoutObserverPattern {


    public static void main(String[] args) {
        DisplayDevice displayDevice = new DisplayDevice("Living Room Display");
        WeatherStation weatherStation = new WeatherStation(displayDevice);

        weatherStation.setTemperature(25.5f);
        weatherStation.setTemperature(30.0f);
    }
}
