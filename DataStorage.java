// DataStorage.java
import java.util.List;

/**
 * The DataStorage interface defines the contract for any class
 * that wishes to provide data persistence capabilities for quiz scores.
 * It specifies methods for saving and loading user scores.
 *
 * Creater: [WAN MOHAMAD HAZIQ BIN WAN ALWI - Member 4]
 * Tester: Yap Sin Er
 */
public interface DataStorage {
    /**
     * Saves a single UserScore object to persistent storage.
     * @param score The UserScore object to be saved.
     */
    void saveScore(UserScore score);

    /**
     * Loads all UserScore objects from persistent storage.
     * @return A List of UserScore objects loaded from storage.
     */
    List<UserScore> loadScores();
}
