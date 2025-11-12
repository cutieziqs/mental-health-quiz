// UserDataManager.java
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The UserDataManager class is responsible for managing the persistence of
 * user quiz scores. It implements the DataStorage interface to provide
 * methods for saving and loading UserScore objects to/from a text file.
 *
 * Creater: [WAN MOHAMAD HAZIQ BIN WAN ALWI - Member 4]
 * Tester: Yap Sin Er
 */
public class UserDataManager implements DataStorage {
    private static final String FILE_PATH = "quiz_scores.txt"; // File to store scores

    /**
     * Saves a single UserScore object to the designated text file.
     * Each score is appended as a new line in the format:
     * "username,scorePercentage,timeTakenSeconds,maxStreak,attemptDateTime"
     *
     * @param score The UserScore object to be saved.
     */
    @Override
    public void saveScore(UserScore score) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            // Append the score's string representation to the file
            writer.write(score.toString());
            writer.newLine(); // Add a new line for the next score
            System.out.println("Score saved successfully: " + score.getUsername());
        } catch (IOException e) {
            System.err.println("Error saving score to file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Loads all UserScore objects from the designated text file.
     * Each line in the file is parsed into a UserScore object.
     * If the file does not exist or is empty, an empty list is returned.
     *
     * @return A List of UserScore objects loaded from the file.
     */
    @Override
    public List<UserScore> loadScores() {
        List<UserScore> scores = new ArrayList<>();
        File file = new File(FILE_PATH);

        // Check if the file exists and is not a directory
        if (!file.exists() || !file.isFile()) {
            System.out.println("Score file not found or is not a regular file. Returning empty list.");
            return scores; // Return empty list if file doesn't exist
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) { // Ignore empty lines
                    try {
                        scores.add(UserScore.fromString(line));
                    } catch (IllegalArgumentException e) {
                        System.err.println("Skipping malformed score line: " + line + " - " + e.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading scores from file: " + e.getMessage());
            e.printStackTrace();
        }
        return scores;
    }

    /**
     * Retrieves the top N scores from the loaded history.
     * This method loads all scores, sorts them, and returns the top N.
     * @param n The number of top scores to retrieve.
     * @return A sorted List of top N UserScore objects.
     */
    public List<UserScore> getTopScores(int n) {
        List<UserScore> allScores = loadScores();
        Collections.sort(allScores); // Sorts using the compareTo method in UserScore (higher score, lower time)
        if (n >= allScores.size()) {
            return allScores;
        } else {
            return new ArrayList<>(allScores.subList(0, n));
        }
    }
}
