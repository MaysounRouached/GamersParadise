package smart_home.controller;

import smart_home.exceptions.GameSyncFailedException;
import smart_home.rooms.GamingRoom;
import smart_home.devices.SmartDevice;
import smart_home.interfaces.GameSyncable;

import java.util.*;


public class GamingHubController {
    private GamingRoom controlledRoom;
    private HashMap<String, String> gameGenreSettings;
    private PriorityQueue<String> gameEvents;
    private ArrayList<String> automationRules;

    public GamingHubController(GamingRoom room) {
        this.controlledRoom = room;
        this.gameEvents = new PriorityQueue<>();
        this.automationRules = new ArrayList<>();
        initializeGenreSettings();
        initializeAutomationRules();
    }

    private void initializeGenreSettings() {
        gameGenreSettings = new HashMap<>();
        gameGenreSettings.put("FPS", "Competitive settings for first-person shooters");
        gameGenreSettings.put("RPG", "Immersive settings for role-playing games");
        gameGenreSettings.put("RACING", "Dynamic settings for racing games");
        gameGenreSettings.put("TOURNAMENT", "Focus settings for tournament games");
        gameGenreSettings.put("STREAMING", "Balanced settings for streaming games");
    }

    private void initializeAutomationRules() {
        automationRules.add("IF game = FPS THEN lights=red temp=18°C");
        automationRules.add("IF session > 2h THEN lights=brighter alert=break");
        automationRules.add("IF streaming THEN lights=studio temp=adjusted");
        automationRules.add("IF midnight THEN lights=dimmed sounds=quiet");
        automationRules.add("IF battery < 20% THEN power_saving_mode=ON");
    }

    public void activateGameMode(String gameGenre) {
        System.out.println("\n==============================");
        System.out.println("GAMING HUB: " + gameGenre.toUpperCase() + " MODE");
        System.out.println("==============================");

        if (!gameGenreSettings.containsKey(gameGenre.toUpperCase())) {
            System.out.println("Unknown game genre. Available genres:");
            for (String genre : gameGenreSettings.keySet()) {
                System.out.println("  - " + genre);
            }
            return;
        }

        controlledRoom.setRoomGamingMode(gameGenre.toUpperCase());
        applyAutomationForGenre(gameGenre.toUpperCase());

        System.out.println(gameGenre.toUpperCase() + " Mode: " + gameGenreSettings.get(gameGenre.toUpperCase()));
    }

    private void applyAutomationForGenre(String genre) {
        System.out.println("\nApplying automation rules for " + genre + ":");

        switch (genre) {
            case "FPS":
                System.out.println("  Lights: Dark red, 40% brightness");
                System.out.println("  Temperature: 18°C (cool for focus)");
                System.out.println("  Sounds: Battle ambiance");
                break;
            case "RPG":
                System.out.println("  Lights: Blue ambiance, 60% brightness");
                System.out.println("  Temperature: 20°C (comfortable immersion)");
                System.out.println("  Sounds: Epic fantasy soundtrack");
                break;
            case "RACING":
                System.out.println("  Lights: Orange pulse effect");
                System.out.println("  Temperature: 19°C (dynamic cooling)");
                System.out.println("  Sounds: Engine rumble, crowd cheers");
                break;
            case "TOURNAMENT":
                System.out.println("  Lights: Purple focus lighting");
                System.out.println("  Temperature: 18°C (optimized for concentration)");
                System.out.println("  Sounds: Neutral ambience");
                break;
            case "STREAMING":
                System.out.println("  Lights: Studio white lighting");
                System.out.println("  Temperature: 21°C (comfortable)");
                System.out.println("  Sounds: Balanced background audio");
                break;
            default:
                System.out.println("  Lights: Standard");
                System.out.println("  Temperature: Default");
                System.out.println("  Sounds: Default");
        }
    }

    public void tournamentPreset() {
        System.out.println("\n==============================");
        System.out.println("TOURNAMENT PRESET ACTIVATION");
        System.out.println("==============================");

        activateGameMode("FPS"); // Default for tournaments

        System.out.println("\nTournament-specific optimizations:");
        System.out.println("  Network: Maximum priority for gaming traffic");
        System.out.println("  Latency: Ultra-low latency mode enabled");
        System.out.println("  Distractions: Non-essential notifications blocked");
        System.out.println("  Performance: Devices at maximum efficiency");
        System.out.println("  Monitoring: Real-time performance tracking");

        System.out.println("\nTournament ready! Good luck!");
    }

    public void streamingSetup() {
        System.out.println("\n==============================");
        System.out.println("STREAMING SETUP ACTIVATION");
        System.out.println("==============================");

        activateGameMode("STREAMING");

        System.out.println("\nStreaming optimizations:");
        System.out.println("  Audio: Voice chat priority, background noise reduction");
        System.out.println("  Video: Studio lighting, camera optimization");
        System.out.println("  Network: Upload bandwidth prioritized");
        System.out.println("  Display: Stream overlay integration");
        System.out.println("  Chat: Moderation tools activated");

        System.out.println("\nStreaming setup complete!");
    }

    public String healthReminder() {
    StringBuilder healthInfo = new StringBuilder();
   
    healthInfo.append("".repeat(25)).append("\n");
    healthInfo.append("   HEALTH & WELLNESS CHECK\n");
    healthInfo.append("️".repeat(25)).append("\n\n");

    if (controlledRoom != null) {
        controlledRoom.checkSessionHealth();
    }

    healthInfo.append("Health Recommendations:\n");
    healthInfo.append("1.  Posture: Sit straight, shoulders relaxed\n");
    healthInfo.append("2. ️ Eyes: Follow 20-20-20 rule (every 20 minutes)\n");
    healthInfo.append("3.  Hydration: Drink water regularly\n");
    healthInfo.append("4.  Movement: Stand up and stretch every hour\n");
    healthInfo.append("5. ️ Breaks: Take 5-10 minute breaks every 60-90 minutes\n");

    if (controlledRoom != null) {
        long sessionMinutes = controlledRoom.getSessionDurationMinutes();
        healthInfo.append("\n Current Session: ").append(sessionMinutes).append(" minutes\n");
       
        if (sessionMinutes > 180) {
            healthInfo.append("\n️  CRITICAL: You've been gaming for over 3 hours!\n");
            healthInfo.append("   Strongly consider ending your session soon.\n");
        } else if (sessionMinutes > 120) {
            healthInfo.append("\n️  WARNING: You've been gaming for over 2 hours!\n");
            healthInfo.append("   Consider taking a break soon.\n");
        }
    }
   
    // Also print to console for debugging
    System.out.println(healthInfo.toString());
   
    return healthInfo.toString();
}

    public void addGameEvent(String event) {
        gameEvents.add(event);
        System.out.println("Game event queued: " + event);
        processGameEvents();
    }

    private void processGameEvents() {
        System.out.println("\nProcessing game events...");
        int processed = 0;

        while (!gameEvents.isEmpty() && processed < 5) {
            String event = gameEvents.poll();
            System.out.println("  Event: " + event + " → Syncing with devices");

            for (SmartDevice device : controlledRoom.getDevices()) {
                if (device instanceof GameSyncable) {
                    try {
                        ((GameSyncable) device).syncWithGame(event.toUpperCase());
                    } catch (Exception e) {
                        System.out.println("Failed to sync " + device.getDeviceName() + " with event " + event);
                    }
                }
                System.out.println("    " + device.getDeviceName() + " responding to " + event);
            }

            processed++;
        }

        if (processed > 0) {
            System.out.println(processed + " game events processed");
        }
    }

    public void displayAutomationRules() {
        System.out.println("\n==============================");
        System.out.println("ACTIVE AUTOMATION RULES");
        System.out.println("==============================");

        for (int i = 0; i < automationRules.size(); i++) {
            System.out.println((i + 1) + ". " + automationRules.get(i));
        }
    }

    public void displayControllerStatus() {
        System.out.println("\n==============================");
        System.out.println("GAMING HUB CONTROLLER STATUS");
        System.out.println("==============================");

        System.out.println("Controlled Room: " + controlledRoom.getRoomName());
        System.out.println("Pending Game Events: " + gameEvents.size());
        System.out.println("Active Rules: " + automationRules.size());

        System.out.println("\nAvailable Game Genres:");
        for (String genre : gameGenreSettings.keySet()) {
            System.out.println("  - " + genre + " : " + gameGenreSettings.get(genre));
        }
    }

    public void turnAllDevicesOn() {
        controlledRoom.turnAllDevicesOn();
    }

    public void turnAllDevicesOff() {
        controlledRoom.turnAllDevicesOff();
    }

    public void displayRoomStatus() {
        controlledRoom.displayRoomStatus();
    }

    // ===== GUI COMPATIBILITY METHODS =====
    public void activateMode(String mode) {
        activateGameMode(mode);
    }

    public void syncWithPC() {
        addGameEvent("SYNC");
    }

    public void checkHealth() {
        healthReminder();
    }

    public ArrayList<SmartDevice> getDevices() {
        return controlledRoom.getDevices();
    }
}