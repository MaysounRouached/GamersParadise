package smart_home.devices;

import smart_home.interfaces.*;
import smart_home.exceptions.GameSyncFailedException;

public class RGBGamingLight extends SmartDevice implements Controllable, EnergyConsumer, RGBControllable, GameSyncable {

    private String color;
    private int brightness;

    public RGBGamingLight(String deviceID, String name) {
        super(deviceID, name);
        this.color = "White";
        this.brightness = 50;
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
        return name + " is " + (powerStatus ? "ON" : "OFF") + ", color: " + color + ", brightness: " + brightness;
    }

    @Override
    public void setGamingMode(String mode) {
        switch(mode.toUpperCase()) {
            case "FPS":
                color = "Red";
                brightness = 40;
                break;
            case "RPG":
                color = "Purple";
                brightness = 60;
                break;
            case "RACING":
                color = "Blue";
                brightness = 80;
                break;
            case "TOURNAMENT":
                color = "Gold";
                brightness = 70;
                break;
            case "STREAMING":
                color = "Cyan";
                brightness = 50;
                break;
            default:
                System.out.println("Mode not supported: " + mode);
        }
        System.out.println(name + " set to " + mode + " mode (Color: " + color + ", Brightness: " + brightness + ")");
    }

    @Override
    public void setColor(String color) {
        this.color = color;
        System.out.println(name + " color set to " + color);
    }

    @Override
    public void setGamingPreset(String preset) {
        setGamingMode(preset);
    }

    @Override
    public int calculatePowerUsage() {
        return powerStatus ? 20 : 0; // Example: 20W when ON
    }

    @Override
    public void syncWithGame(String event) throws GameSyncFailedException {
        switch(event.toUpperCase()) {
            case "KILL":
                color = "Yellow";
                break;
            case "VICTORY":
                color = "Green";
                break;
            case "ACHIEVEMENT":
                color = "Magenta";
                break;
            case "DEFEAT":
                color = "Gray";
                break;
            default:
                throw new GameSyncFailedException("Cannot sync with event: " + event);
        }
        System.out.println(name + " responding to game event: " + event + " (Color: " + color + ")");
    }
}