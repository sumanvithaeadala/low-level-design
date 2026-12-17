package org.BehaviouralPatterns.ObserverPattern.Before;

public class DisplayDevice {

    private String name;

    public DisplayDevice(String name) {
        this.name = name;
    }

    public void showTemperature(float temperature) {
        System.out.println(name + " is displaying temperature: " + temperature + "°C");
    }

    public void setTemperature(float temperature) {
        System.out.println(name + " received temperature update: " + temperature + "°C");
    }
}
