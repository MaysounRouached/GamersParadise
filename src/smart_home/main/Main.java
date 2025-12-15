package smart_home.main;

import smart_home.rooms.GamingRoom;
import smart_home.rooms.GamerHome;
import smart_home.devices.*;
import smart_home.controller.GamingHubController;
import gui.MainGUI;

import java.util.*;
import javax.swing.*;


public class Main {
    public static void main(String[] args) {
        System.out.println("".repeat(55));
        System.out.println("        GAMER'S PARADISE SMART HOME SYSTEM        ");
        System.out.println("".repeat(55) + "\n");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose Interface:");
        System.out.println("1. Console Interface (Text-based)");
        System.out.println("2. GUI Interface (Graphical)");
        System.out.println("3. Run Tests");
        System.out.print("\nEnter choice (1-3): ");

        try {
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> runConsoleInterface();
                case 2 -> runGUIInterface();
                case 3 -> runTests();
                default -> {
                    System.out.println("Invalid choice! Running console interface...");
                    runConsoleInterface();
                }
            }
        } catch (Exception e) {
            System.out.println("Invalid input! Running console interface...");
            runConsoleInterface();
        }

        scanner.close();
    }

    private static void runConsoleInterface() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("      CONSOLE INTERFACE - GAMER'S PARADISE      ");
        System.out.println("=".repeat(60));

        // Devices
        RGBGamingLight rgbLight = new RGBGamingLight("L1", "Nexus RGB Lights");
        GamingThermostat thermostat = new GamingThermostat("T1", "Climate Pro Thermostat");
        SmartGamingChair gamingChair = new SmartGamingChair("C1", "Titan X Gaming Chair");
        AmbientSoundSystem soundSystem = new AmbientSoundSystem("SOUND01", "Battle Sound System");

        // Room
        GamingRoom battleStation = new GamingRoom("Battle Station");
        battleStation.addDevice(rgbLight);
        battleStation.addDevice(thermostat);
        battleStation.addDevice(gamingChair);
        battleStation.addDevice(soundSystem);  

        // Controller
        GamingHubController controller = new GamingHubController(battleStation);

        // Home
        GamerHome home = new GamerHome("Pro Gamer Villa");
        home.addRoom(battleStation);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            displayConsoleMenu();
            System.out.print("\nEnter your choice (1-11): ");

            try {
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1 -> battleStation.turnAllDevicesOn();
                    case 2 -> battleStation.turnAllDevicesOff();
                    case 3 -> {
                        System.out.print("Enter gaming mode (FPS/RPG/RACING/TOURNAMENT/STREAMING): ");
                        controller.activateGameMode(scanner.next());
                    }
                    case 4 -> controller.tournamentPreset();
                    case 5 -> controller.streamingSetup();
                    case 6 -> controller.healthReminder();
                    case 7 -> controller.displayRoomStatus();
                    case 8 -> {
                        System.out.print("Enter game event (VICTORY/DEFEAT/KILL/ACHIEVEMENT): ");
                        controller.addGameEvent(scanner.next());
                    }
                    case 9 -> home.displayHomeStatus();
                    case 10 -> {
                        System.out.println("\n Thank you for using Gamer's Paradise!");
                        running = false;
                    }
                    default -> System.out.println(" Invalid choice! Please try again.");
                }


                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
                scanner.nextLine();

            } catch (Exception e) {
                System.out.println(" Invalid input! Please enter a number.");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    private static void displayConsoleMenu() {
    System.out.println("\n" + "".repeat(30));
    System.out.println("           MAIN MENU           ");
    System.out.println("".repeat(30));
    System.out.println("\n1.   Turn All Devices ON");
    System.out.println("2.   Turn All Devices OFF");
    System.out.println("3.   Activate Gaming Mode");
    System.out.println("4.   Tournament Preset");
    System.out.println("5.   Streaming Setup");
    System.out.println("6.   Health Reminder");
    System.out.println("7.   Display Room Status");
    System.out.println("8.   Add Game Event");
    System.out.println("9.   Display Home Status");
    System.out.println("10.  Exit");
}


    private static void runGUIInterface() {
        SwingUtilities.invokeLater(() -> {
            try {
                System.out.println("Starting GUI Interface...");

                RGBGamingLight rgbLight = new RGBGamingLight("L1", "Nexus RGB Lights");
                GamingThermostat thermostat = new GamingThermostat("T1", "Climate Pro Thermostat");
                SmartGamingChair gamingChair = new SmartGamingChair("C1", "Titan X Gaming Chair");

                GamingRoom battleStation = new GamingRoom("Battle Station");
                battleStation.addDevice(rgbLight);
                battleStation.addDevice(thermostat);
                battleStation.addDevice(gamingChair);
                battleStation.turnAllDevicesOn();

                GamingHubController controller = new GamingHubController(battleStation);

                new MainGUI(controller);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                        "Error starting GUI: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private static void runTests() {
        System.out.println("\n🧪 Running basic tests (no JUnit detected)\n");

        runBasicDeviceTest();
        runBasicRoomTest();
        runBasicHomeTest();

        System.out.println("\nALL TESTS COMPLETED");
    }

    private static void runBasicDeviceTest() {
        System.out.println("\n[DEVICE TEST]");

        RGBGamingLight light = new RGBGamingLight("D1", "Test Light");
        light.turnOn();
        System.out.println(" Light OK → " + light.getStatus());

        GamingThermostat th = new GamingThermostat("D2", "Test Thermostat");
        th.turnOn();
        System.out.println(" Thermostat OK → " + th.getStatus());

        SmartGamingChair chair = new SmartGamingChair("D3", "Test Chair");
        chair.turnOn();
        System.out.println(" Chair OK → " + chair.getStatus());
    }

    private static void runBasicRoomTest() {
        System.out.println("\n[ROOM TEST]");

        GamingRoom room = new GamingRoom("Test Room");
        room.addDevice(new RGBGamingLight("R1", "Room Light"));
        room.addDevice(new GamingThermostat("R2", "Room Thermostat"));

        room.turnAllDevicesOn();
        System.out.println(" Room OK");
    }

    private static void runBasicHomeTest() {
        System.out.println("\n[HOME TEST]");

        GamerHome home = new GamerHome("Test Home");
        home.addRoom(new GamingRoom("Room 1"));
        home.addRoom(new GamingRoom("Room 2"));

        home.displayHomeStatus();
        System.out.println(" Home OK");
    }
}
