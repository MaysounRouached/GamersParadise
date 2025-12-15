package smart_home.devices;

import smart_home.interfaces.*;

public class AmbientSoundSystem extends SmartDevice implements Controllable, AudioControllable, GameSyncable {

    private int volume;
    private String currentGenre;

    public AmbientSoundSystem(String deviceID, String name) {
        super(deviceID, name);
        this.volume = 50;
        this.currentGenre = "None";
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
        return name + " is " + (powerStatus ? "ON" : "OFF") + ", volume: " + volume + ", genre: " + currentGenre;
    }

    @Override
    public void setGamingMode(String mode) {
        switch(mode.toUpperCase()) {
            case "FPS":
                currentGenre = "Battle Ambience";
                System.out.println(name + " set to FPS mode (genre: Battle Ambience)");
                break;
            case "RPG":
                currentGenre = "Fantasy Ambience";
                System.out.println(name + " set to RPG mode (genre: Fantasy Ambience)");
                break;
            case "RACING":
                currentGenre = "Fast Beat";
                System.out.println(name + " set to RACING mode (genre: Fast Beat)");
                break;
            case "TOURNAMENT":
                currentGenre = "Competition Ambience";
                System.out.println(name + " set to TOURNAMENT mode (genre: Competition Ambience)");
                break;
            case "STREAMING":
                currentGenre = "Streaming Optimized";
                System.out.println(name + " set to STREAMING mode (genre: Streaming Optimized)");
                break;
            default:
                System.out.println("Mode not supported: " + mode);
        }
    }

    @Override
    public void setVolume(int level) {
        volume = Math.max(0, Math.min(100, level));
        System.out.println(name + " volume set to " + volume);
    }

    @Override
    public void playGenreSound(String genre) {
        currentGenre = genre;
        System.out.println(name + " playing " + genre + " sounds");
    }

    @Override
    public void stopSound() {
        System.out.println(name + " stopped sound");
    }

    @Override
    public void syncWithGame(String event) {
        switch(event.toLowerCase()) {
            case "cutscene":
                setVolume(volume / 2);
                break;
            case "battle":
                setVolume(Math.min(100, volume + 20));
                break;
            case "kill":
            case "victory":
                setVolume(Math.min(100, volume + 10));
                break;
            default:
                System.out.println("No sound change for event: " + event);
        }
    }
}
