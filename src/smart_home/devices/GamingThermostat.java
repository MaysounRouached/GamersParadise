package smart_home.devices;

import smart_home.interfaces.*;

public class GamingThermostat extends SmartDevice implements Controllable, EnergyConsumer, Schedulable {

    private int temperature;
    private String schedule;

    public GamingThermostat(String deviceID, String name) {
        super(deviceID, name);
        this.temperature = 22; // default
        this.schedule = "None";
    }

    @Override
    public void turnOn() {
        powerStatus = true;
        System.out.println(name + " turned ON");
    }

    @Override
    public void turnOff() {
        powerStatus = false;
        System.out.println(name + " turned OFF");
    }

    @Override
    public String getStatus() {
        return name + " is " + (powerStatus ? "ON" : "OFF") + ", temp: " + temperature + "°C, schedule: " + schedule;
    }

    @Override
    public void setGamingMode(String mode) {
        switch(mode.toUpperCase()) {
            case "FPS":
                temperature = 18; // Cool for focus
                System.out.println(name + " set to FPS mode (temp: 18°C)");
                break;
            case "RPG":
                temperature = 22; // Cozy
                System.out.println(name + " set to RPG mode (temp: 22°C)");
                break;
            case "RACING":
                temperature = 19; // Alertness
                System.out.println(name + " set to RACING mode (temp: 19°C)");
                break;
            case "TOURNAMENT":
                temperature = 17; // Optimized
                System.out.println(name + " set to TOURNAMENT mode (temp: 17°C)");
                break;
            case "STREAMING":
                temperature = 20; // Neutral
                System.out.println(name + " set to STREAMING mode (temp: 20°C)");
                break;
            default:
                System.out.println("Mode not supported: " + mode);
        }
    }

    public void setTemperature(int temp) {
        this.temperature = temp;
        System.out.println(name + " temperature set to " + temp + "°C");
    }

    @Override
    public void setSchedule(String schedule) {
        this.schedule = schedule;
        System.out.println(name + " schedule set to " + schedule);
    }

    @Override
    public int calculatePowerUsage() {
        return powerStatus ? 100 : 0; // example: 100W
    }
}
