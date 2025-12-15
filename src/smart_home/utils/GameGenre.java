package smart_home.utils;
import java.util.HashMap;


public class GameGenre {
    private String name;
    private String description;
    private HashMap<String, String> deviceSettings;
   
    public GameGenre(String name, String description) {
        this.name = name;
        this.description = description;
        this.deviceSettings = new HashMap<>();
        initializeDefaultSettings();
    }
   
    private void initializeDefaultSettings() {
        deviceSettings.put("lights", "Default");
        deviceSettings.put("temperature", "22");
        deviceSettings.put("sound", "Default");
        deviceSettings.put("vibration", "Off");
    }
   
    public void setDeviceSetting(String device, String setting) {
        deviceSettings.put(device.toLowerCase(), setting);
    }
   
    public String getDeviceSetting(String device) {
        return deviceSettings.getOrDefault(device.toLowerCase(), "Default");
    }
   
    public void displayGenreInfo() {
        System.out.println("\n Genre: " + name);
        System.out.println("   Description: " + description);
        System.out.println("   Device Settings:");
        for (String device : deviceSettings.keySet()) {
            System.out.println("     • " + device + ": " + deviceSettings.get(device));
        }
    }
   
    // Getters
    public String getName() { return name; }
    public String getDescription() { return description; }
    public HashMap<String, String> getDeviceSettings() { return deviceSettings; }
}
