package smart_home.interfaces;

public interface AudioControllable {
    void setVolume(int level); // 0-100
    void playGenreSound(String genre);
    void stopSound();
}

