package smart_home.devices;

public abstract class SmartDevice {
    protected String deviceID;
    protected String name;
    protected boolean powerStatus;

    public SmartDevice(String deviceID, String name) {
        this.deviceID = deviceID;
        this.name = name;
        this.powerStatus = false; // initially off
    }

    // Abstract methods
    public abstract void turnOn();
    public abstract void turnOff();
    public abstract String getStatus();
    public abstract void setGamingMode(String mode);

    // Getters
    public String getDeviceID() {
        return deviceID;
    }

    public String getDeviceName() {
        return name;
    }

    public boolean isPoweredOn() {
        return powerStatus;
    }
}