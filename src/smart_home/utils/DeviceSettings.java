package smart_home.utils;

import smart_home.utils.GamingMode;

public class DeviceSettings {
    private String deviceType;
    private boolean isEnabled;
    private int intensity;
    private String color;
    private double value;
    private String mode;

    public DeviceSettings(String deviceType) {
        this.deviceType = deviceType;
        this.isEnabled = true;
        this.intensity = 50;
        this.color = "White";
        this.value = 22.0;
        this.mode = "Normal";
    }

    public DeviceSettings(String deviceType, boolean isEnabled,
                          int intensity, String color, double value, String mode) {
        this.deviceType = deviceType;
        this.isEnabled = isEnabled;
        this.intensity = intensity;
        this.color = color;
        this.value = value;
        this.mode = mode;
    }

    public void applyGamingMode(GamingMode gamingMode) {
        switch (deviceType.toLowerCase()) {
            case "light" -> {
                this.color = gamingMode.getLightColor();
                this.intensity = gamingMode.getOptimalBrightness();
                this.mode = gamingMode.getDisplayName();
            }
            case "thermostat" -> {
                this.value = gamingMode.getOptimalTemperature();
                this.mode = gamingMode.getDisplayName();
            }
            case "chair" -> {
                this.intensity = 30;
                this.mode = gamingMode.getDisplayName();
            }
        }
    }

    public void displaySettings() {
        System.out.println("\n⚙️  " + deviceType.toUpperCase() + " Settings:");
        System.out.println("   Enabled: " + (isEnabled ? "Yes" : "No"));
        System.out.println("   Mode: " + mode);

        switch (deviceType.toLowerCase()) {
            case "light" -> {
                System.out.println("   Color: " + color);
                System.out.println("   Brightness: " + intensity + "%");
            }
            case "thermostat" -> System.out.println("   Temperature: " + value + "°C");
            case "chair" -> System.out.println("   Vibration Intensity: " + intensity + "%");
        }
    }

    // Getters and Setters
    public String getDeviceType() { return deviceType; }
    public boolean isEnabled() { return isEnabled; }
    public void setEnabled(boolean enabled) { isEnabled = enabled; }
    public int getIntensity() { return intensity; }
    public void setIntensity(int intensity) { this.intensity = intensity; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }
    public String getMode() { return mode; }
    public void setMode(String mode) { this.mode = mode; }
}
