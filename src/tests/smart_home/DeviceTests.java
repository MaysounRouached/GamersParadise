package tests.smart_home;

import smart_home.devices.*;

public class DeviceTests {
    public static void main(String[] args) {
        // RGB Light
        RGBGamingLight light = new RGBGamingLight("L1", "RGB Light");
        light.turnOn();
        light.setGamingPreset("FPS Mode");
        System.out.println(light.getStatus());
        System.out.println("Power: " + light.calculatePowerUsage() + "W");

        // Thermostat
        GamingThermostat thermo = new GamingThermostat("T1", "Thermostat");
        thermo.turnOn();
        thermo.setGamingMode("Focus Mode");
        System.out.println(thermo.getStatus());
        System.out.println("Power: " + thermo.calculatePowerUsage() + "W");

        // Gaming Chair
        SmartGamingChair chair = new SmartGamingChair("C1", "Gaming Chair");
        chair.turnOn();
        chair.heat();
        chair.vibrate("pulse");
        System.out.println(chair.getStatus());
        System.out.println("Power: " + chair.calculatePowerUsage() + "W");


        // Ambient Sound System
        AmbientSoundSystem sound = new AmbientSoundSystem("S1", "Sound System");
        sound.turnOn();
        sound.playGenreSound("Battle Ambience");
        sound.syncWithGame("cutscene");
        System.out.println(sound.getStatus());
    }
}

