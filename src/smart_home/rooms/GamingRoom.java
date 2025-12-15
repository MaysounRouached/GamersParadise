package smart_home.rooms;

import smart_home.exceptions.GameSyncFailedException;

import smart_home.devices.SmartDevice;
import smart_home.interfaces.EnergyConsumer;
import smart_home.interfaces.GameSyncable;

import java.util.*;



public class GamingRoom {
    private String roomName;
    private ArrayList<SmartDevice> devices;
    private HashMap<String, String> gamingPresets;
    private long sessionStartTime;
    private boolean isActive;

    public GamingRoom(String roomName) {
        this.roomName = roomName;
        this.devices = new ArrayList<>();
        this.gamingPresets = new HashMap<>();
        this.sessionStartTime = 0;
        this.isActive = false;
        initializePresets();
    }

    private void initializePresets() {
        gamingPresets.put("FPS", "First Person Shooter Mode");
        gamingPresets.put("RPG", "Role Playing Game Mode");
        gamingPresets.put("RACING", "Racing Game Mode");
        gamingPresets.put("STRATEGY", "Strategy Game Mode");
        gamingPresets.put("TOURNAMENT", "Competition Mode");
        gamingPresets.put("STREAMING", "Streaming Mode");
        gamingPresets.put("CASUAL", "Casual Gaming Mode");
    }

    public void addDevice(SmartDevice device) {
        devices.add(device);
        System.out.println("Added " + device.getDeviceName() + " to " + roomName);
    }

    public void removeDevice(String deviceId) {
        devices.removeIf(device -> device.getDeviceID().equals(deviceId));
    }

    public void setRoomGamingMode(String mode) {
        System.out.println("\n🎮 Setting " + roomName + " to " + mode + " Mode");

        if (!gamingPresets.containsKey(mode.toUpperCase())) {
            System.out.println("⚠️  Warning: " + mode + " is not a valid gaming mode");
            return;
        }

        for (SmartDevice device : devices) {
            device.setGamingMode(mode);
            device.turnOn();
        }

        isActive = true;
        sessionStartTime = System.currentTimeMillis();

        System.out.println("✅ " + gamingPresets.get(mode.toUpperCase()) + " activated!");
    }

    public void turnAllDevicesOn() {
        System.out.println("\n🔌 Turning ON all devices in " + roomName);
        for (SmartDevice device : devices) {
            device.turnOn();
        }
        isActive = true;
        sessionStartTime = System.currentTimeMillis();
    }

    public void turnAllDevicesOff() {
        System.out.println("\n🔌 Turning OFF all devices in " + roomName);
        for (SmartDevice device : devices) {
            device.turnOff();
        }
        isActive = false;
        sessionStartTime = 0;
    }

    public void checkSessionHealth() {
        if (!isActive || sessionStartTime == 0) return;

        long sessionDuration = (System.currentTimeMillis() - sessionStartTime) / (1000 * 60); // minutes
        if (sessionDuration >= 120) { // 2 hours
            System.out.println("\n HEALTH REMINDER - " + roomName);
            System.out.println("You've been gaming for " + sessionDuration + " minutes!");
            System.out.println(" Take a 15-minute break, stretch, and hydrate!");

            for (SmartDevice device : devices) {
                System.out.println("-> " + device.getDeviceName() + ": Break reminder sent");
            }
        }
    }

    public double calculateTotalEnergyUsage() {
        double totalEnergy = 0;
        for (SmartDevice device : devices) {
            if (device instanceof EnergyConsumer) {
                totalEnergy += ((EnergyConsumer) device).calculatePowerUsage();
            }
        }
        return totalEnergy;
    }

    public void displayRoomStatus() {
        System.out.println("\n " + roomName.toUpperCase() + " STATUS");
        System.out.println("========================================");
        System.out.println("Active Session: " + (isActive ? "Yes" : "No"));
        System.out.println("Number of Devices: " + devices.size());
        System.out.println("\nDevices:");

        for (SmartDevice device : devices) {
            System.out.println("  • " + device.getStatus());
        }

        if (isActive && sessionStartTime > 0) {
            long sessionMinutes = (System.currentTimeMillis() - sessionStartTime) / (1000 * 60);
            System.out.println("\n⏱️  Session Duration: " + sessionMinutes + " minutes");
        }
    }

        public void processGameEvent(String event) {
            System.out.println("\nProcessing game events...");
            for (SmartDevice device : devices) {
                if (device instanceof GameSyncable) {
                    try {
                        ((GameSyncable) device).syncWithGame(event);
                    } catch (Exception e) { // or GameSyncFailedException if you have it
                        System.out.println("⚠️  Failed to sync " + device.getDeviceName() + ": " + e.getMessage());
                    }
                }
            }
            System.out.println("1 game events processed");
        }


    public ArrayList<SmartDevice> getDevices() {
        return devices;
    }

    public String getRoomName() {
        return roomName;
    }

    public boolean isActive() {
        return isActive;
    }

    public long getSessionDurationMinutes() {
        if (!isActive || sessionStartTime == 0) return 0;
        return (System.currentTimeMillis() - sessionStartTime) / (1000 * 60);
    }
}
