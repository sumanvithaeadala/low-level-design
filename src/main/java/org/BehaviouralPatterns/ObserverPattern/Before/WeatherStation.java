package org.BehaviouralPatterns.ObserverPattern.Before;

public class WeatherStation {

    private float temperature;
    private DisplayDevice displayDevice; // can be multiple devices in real implementation

    public WeatherStation(DisplayDevice displayDevice) {
        this.displayDevice = displayDevice;
    }

    public void setTemperature(float temperature) {
        this.temperature = temperature;
        notifyDevice();
    }

    public void notifyDevice() {
        displayDevice.showTemperature(temperature);
    }


}
