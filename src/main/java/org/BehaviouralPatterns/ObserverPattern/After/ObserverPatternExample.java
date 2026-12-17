package org.BehaviouralPatterns.ObserverPattern.After;


import java.util.ArrayList;
import java.util.List;

//Observer Interface
interface Observer {
    void update(float temperature);
}

class MobileDevice implements Observer {
    private String mobileDeviceName;
    MobileDevice(String deviceName) {
        this.mobileDeviceName = deviceName;
    }
    @Override
    public void update(float temperature) {
        System.out.println("Mobile Device "+ mobileDeviceName+" received temperature update: " + temperature + "°C");
    }
}

class DisplayDevice implements Observer {
    private String deviceName;
    DisplayDevice(String deviceName) {
        this.deviceName = deviceName;
    }
    @Override
    public void update(float temperature) {
        System.out.println("Display Device "+ deviceName +"received temperature update: " + temperature + "°C");
    }
}

//Subject Interface
interface Subject {
    void attachObserver(Observer observer);
    void detachObserver(Observer observer);
    void notifyObservers();
}

class WeatherStation implements Subject {
    private float temperature;
    private List<Observer> observers;

    public WeatherStation() {
        observers = new ArrayList<>();
    }

    public void setTemperature(float temperature) {
        this.temperature = temperature;
        notifyObservers();
    }

    @Override
    public void attachObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void detachObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(temperature);
        }
    }
}

public class ObserverPatternExample {

    public static void main(String[] args) {

        //Creating a publisher
        WeatherStation weatherStation = new WeatherStation();

        //Creating subscribers
        DisplayDevice displayDevice = new DisplayDevice("Living Room Display");
        MobileDevice mobileDevice = new MobileDevice("User's Phone");
        MobileDevice mobileDevice2 = new MobileDevice("User's Tablet");

        weatherStation.attachObserver(displayDevice);
        weatherStation.attachObserver(mobileDevice);
        weatherStation.attachObserver(mobileDevice2);

        weatherStation.setTemperature(25.5f);

        //update the temperature again
        weatherStation.setTemperature(30.0f);

        //try to detach a device
        weatherStation.detachObserver(mobileDevice2);
        weatherStation.setTemperature(28.0f);
    }
}
