package smart_home.devices;

import smart_home.interfaces.*;

public class SmartGamingChair extends SmartDevice implements Controllable, EnergyConsumer, HapticFeedback {

    private boolean heating;
    private boolean cooling;

    public SmartGamingChair(String deviceID, String name) {
        super(deviceID, name);
        heating = false;
        cooling = false;
    }

    @Override
    public void turnOn() {
        powerStatus = true;
        System.out.println(name + " turned ON");
    }

    @Override
    public void turnOff() {
        powerStatus = false;
        heating = false;
        cooling = false;
        System.out.println(name + " turned OFF");
    }

    @Override
    public String getStatus() {
        return name + " is " + (powerStatus ? "ON" : "OFF") + ", heating: " + heating + ", cooling: " + cooling;
    }

    @Override
    public void setGamingMode(String mode) {
        // Reset previous settings
        heating = false;
        cooling = false;

        switch(mode.toUpperCase()) {
            case "FPS":
                cooling = true; // FPS: focus and cool
                System.out.println(name + " set to FPS mode (cooling ON)");
                break;
            case "RPG":
                heating = true; // RPG: cozy ambiance
                System.out.println(name + " set to RPG mode (heating ON)");
                break;
            case "RACING":
                cooling = true; // RACING: stay alert
                System.out.println(name + " set to RACING mode (cooling ON)");
                break;
            case "TOURNAMENT":
                cooling = true; heating = true; // TOURNAMENT: fully optimized
                System.out.println(name + " set to TOURNAMENT mode (heating & cooling ON)");
                break;
            case "STREAMING":
                // streaming: neutral comfort
                System.out.println(name + " set to STREAMING mode (normal comfort)");
                break;
            default:
                System.out.println("Mode not supported: " + mode);
        }
    }

    public void heat() { 
        heating = true; 
        System.out.println(name + " heating ON"); 
    }

    public void cool() { 
        cooling = true; 
        System.out.println(name + " cooling ON"); 
    }

    @Override
    public void vibrate(String pattern) {
        System.out.println(name + " vibrating: " + pattern);
    }

    @Override
    public int calculatePowerUsage() {
        int power = 50; // base power
        if(heating) power += 20;
        if(cooling) power += 20;
        return powerStatus ? power : 0;
    }
}
