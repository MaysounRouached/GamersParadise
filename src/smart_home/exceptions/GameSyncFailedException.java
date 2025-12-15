package smart_home.exceptions;


public class GameSyncFailedException extends Exception {
    public GameSyncFailedException() {
        super();
    }

    public GameSyncFailedException(String message) {
        super(message);
    }
}
