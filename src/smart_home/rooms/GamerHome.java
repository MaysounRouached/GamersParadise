package smart_home.rooms;

import java.util.*;


public class GamerHome {
    private String homeName;
    private HashMap<String, GamingRoom> rooms;
    private String currentHomeMode;

    public GamerHome(String homeName) {
        this.homeName = homeName;
        this.rooms = new HashMap<>();
        this.currentHomeMode = "NORMAL";
    }

    public void addRoom(GamingRoom room) {
        rooms.put(room.getRoomName(), room);
        System.out.println("Added room: " + room.getRoomName() + " to " + homeName);
    }

    public void removeRoom(String roomName) {
        if (rooms.containsKey(roomName)) {
            rooms.remove(roomName);
            System.out.println("Removed room: " + roomName);
        }
    }

    public void activateHomeMode(String mode) {
        mode = mode.toUpperCase();
        if (!List.of("FPS", "RPG", "RACING", "TOURNAMENT", "STREAMING").contains(mode)) {
            System.out.println("Mode not supported: " + mode);
            return;
        }

        System.out.println("\n" + "".repeat(25));
        System.out.println("   ACTIVATING HOME MODE - " + mode + " - " + homeName.toUpperCase());
        System.out.println("".repeat(25));

        currentHomeMode = mode;

        for (GamingRoom room : rooms.values()) {
            room.setRoomGamingMode(mode);
        }

        System.out.println("\nHome-wide optimizations applied for mode: " + mode);
    }

    public void friendVisitPreset(int numberOfFriends) {
        System.out.println("\n" + "".repeat(25));
        System.out.println("   FRIEND VISIT PRESET - " + numberOfFriends + " FRIENDS");
        System.out.println("".repeat(25));

        currentHomeMode = "FRIEND_VISIT_" + numberOfFriends;

        for (GamingRoom room : rooms.values()) {
            // Default mode for group/friend gaming
            room.setRoomGamingMode("FPS");
        }

        System.out.println("\n Setup for " + numberOfFriends + " players:");
        if (numberOfFriends == 1) {
            System.out.println("   1v1 Duel setup activated");
        } else if (numberOfFriends <= 4) {
            System.out.println("   Squad gaming with " + numberOfFriends + " players");
            System.out.println("   Extra controllers configured");
            System.out.println("   Snack station activated");
        } else {
            System.out.println("   Tournament setup for " + numberOfFriends + " players");
            System.out.println("   Multiple stations configured");
            System.out.println("   Spectator area optimized");
        }
    }

    public void displayHomeStatus() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("   " + homeName.toUpperCase() + " - SMART HOME STATUS");
        System.out.println("=".repeat(50));

        System.out.println("\n Home Configuration:");
        System.out.println("   • Current Mode: " + currentHomeMode);
        System.out.println("   • Total Rooms: " + rooms.size());

        System.out.println("\n Room Details:");
        for (GamingRoom room : rooms.values()) {
            System.out.println("\n   --- " + room.getRoomName().toUpperCase() + " ---");
            System.out.println("   Active: " + (room.isActive() ? "Yes" : "No"));
            System.out.println("   Devices: " + room.getDevices().size());

            if (room.isActive()) {
                System.out.println("   Session: " + room.getSessionDurationMinutes() + " minutes");
            }
        }
    }

    public HashMap<String, GamingRoom> getRooms() {
        return rooms;
    }

    public String getHomeName() {
        return homeName;
    }

    public String getCurrentHomeMode() {
        return currentHomeMode;
    }
}
