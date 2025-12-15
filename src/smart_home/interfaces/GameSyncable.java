package smart_home.interfaces;

import smart_home.exceptions.GameSyncFailedException;

public interface GameSyncable {
    void syncWithGame(String event) throws GameSyncFailedException;
}
