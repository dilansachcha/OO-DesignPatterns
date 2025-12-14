package com.smarthome.hub;

import java.util.ArrayList;
import java.util.List;

interface SmartHomeHub {
    void registerDevice(Device device);
    void deviceChanged(Device device);
}

interface Device {
    void setMediator(SmartHomeHub hub);
    String getName();
    void onEvent();
}

class CentralHub implements SmartHomeHub {
    private List<Device> devices = new ArrayList<>();

    @Override
    public void registerDevice(Device device) {
        devices.add(device);
        device.setMediator(this);
    }

    @Override
    public void deviceChanged(Device reportingDevice) {
        System.out.println("[hub] Event received from: " + reportingDevice.getName());
        if (reportingDevice.getName().equals("Security Camera")) {
            System.out.println("[hub] Motion detected! Coordinating actions...");
            //react krn device ek
            for (Device device : devices) {
                if (device.getName().equals("Living Room Light")) {
                    ((Light) device).turnOn();
                }
                if (device.getName().equals("Thermostat")) {
                    ((Thermostat) device).adjustForPresence();
                }
            }
            System.out.println("[hub] Notification sent to homeowner!");
        }
    }
}

class Light implements Device {
    private String name;
    private SmartHomeHub hub;

    public Light(String name) { this.name = name; }

    @Override
    public void setMediator(SmartHomeHub hub) { this.hub = hub; }

    @Override
    public String getName() { return name; }

    @Override
    public void onEvent() {
        System.out.println(name + " has no event to report.");
    }

    public void turnOn() {
        System.out.println("[action] " + name + " is turning ON.");
    }
}

class Thermostat implements Device {
    private String name;
    private SmartHomeHub hub;

    public Thermostat(String name) { this.name = name; }

    @Override
    public void setMediator(SmartHomeHub hub) { this.hub = hub; }

    @Override
    public String getName() { return name; }

    @Override
    public void onEvent() {
        System.out.println(name + " has no event to report.");
    }

    public void adjustForPresence() {
        System.out.println("[action] " + name + " is adjusting temperature for presence.");
    }
}

class SecurityCamera implements Device {
    private String name;
    private SmartHomeHub hub;

    public SecurityCamera(String name) { this.name = name; }

    @Override
    public void setMediator(SmartHomeHub hub) { this.hub = hub; }

    @Override
    public String getName() { return name; }

    @Override
    public void onEvent() {
        System.out.println(name + " detected motion!");
        hub.deviceChanged(this);
    }
}

public class SmartHomeSystem {
    public static void main(String[] args) {
        SmartHomeHub hub = new CentralHub();

        Device light = new Light("Living Room Light");
        Device thermostat = new Thermostat("Thermostat");
        Device camera = new SecurityCamera("Security Camera");

        hub.registerDevice(light);
        hub.registerDevice(thermostat);
        hub.registerDevice(camera);

        System.out.println("Smart Home System Started");
        System.out.println("Event Simulation...");

        camera.onEvent();
    }
}
