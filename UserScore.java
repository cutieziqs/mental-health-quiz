// UserScore.java
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * The UserScore class represents a single quiz attempt by a user.
 * It stores the username, score percentage, time taken, maximum streak achieved,
 * and the timestamp of the attempt.
 *
 * This class implements Comparable<UserScore> to allow for custom sorting
 * primarily by score percentage (descending) and then by time taken (ascending) for ties.
 * It also implements Serializable to allow saving/loading to a file, though for simplicity
 * we will use string parsing for text file storage.
 * Creator: [WAN MOHAMAD HAZIQ BIN WAN ALWI - Member 4]
 * Tester: Yap Sin Er
 */
public class UserScore implements Comparable<UserScore>, Serializable {
    private static final long serialVersionUID = 1L; // For serialization
    private String username;
    private int scorePercentage;
    private long timeTakenSeconds;
    private int maxStreak;
    private LocalDateTime attemptDateTime; // Using LocalDateTime for timestamp

    /**
     * Constructor for UserScore.
     * @param username The name of the user.
     * @param scorePercentage The percentage score achieved in the quiz.
     * @param timeTakenSeconds The time taken to complete the quiz in seconds.
     * @param maxStreak The maximum streak achieved during the quiz.
     */
    public UserScore(String username, int scorePercentage, long timeTakenSeconds, int maxStreak) {
        this.username = username;
        this.scorePercentage = scorePercentage;
        this.timeTakenSeconds = timeTakenSeconds;
        this.maxStreak = maxStreak;
        this.attemptDateTime = LocalDateTime.now(); // Set current time on creation
    }

    /**
     * Constructor for UserScore when loading from storage with a specific timestamp.
     * @param username The name of the user.
     * @param scorePercentage The percentage score achieved in the quiz.
     * @param timeTakenSeconds The time taken to complete the quiz in seconds.
     * @param maxStreak The maximum streak achieved during the quiz.
     * @param dateTimeString The timestamp of the attempt as a String (ISO_LOCAL_DATE_TIME format).
     */
    public UserScore(String username, int scorePercentage, long timeTakenSeconds, int maxStreak, String dateTimeString) {
        this.username = username;
        this.scorePercentage = scorePercentage;
        this.timeTakenSeconds = timeTakenSeconds;
        this.maxStreak = maxStreak;
        this.attemptDateTime = LocalDateTime.parse(dateTimeString, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }

    // Getters for all properties
    public String getUsername() {
        return username;
    }

    public int getScorePercentage() {
        return scorePercentage;
    }

    public long getTimeTakenSeconds() {
        return timeTakenSeconds;
    }

    public int getMaxStreak() {
        return maxStreak;
    }

    public LocalDateTime getAttemptDateTime() {
        return attemptDateTime;
    }

    /**
     * Compares this UserScore object with another for ranking purposes.
     * Scores are primarily sorted in descending order of score percentage.
     * If scores are tied, they are then sorted in ascending order of time taken.
     *
     * @param other The other UserScore object to compare to.
     * @return A negative integer, zero, or a positive integer as this object
     * is less than, equal to, or greater than the specified object.
     */
    @Override
    public int compareTo(UserScore other) {
        // Sort by score percentage in descending order (higher score first)
        int scoreComparison = Integer.compare(other.scorePercentage, this.scorePercentage);
        if (scoreComparison != 0) {
            return scoreComparison;
        }

        // If scores are tied, sort by time taken in ascending order (less time first)
        return Long.compare(this.timeTakenSeconds, other.timeTakenSeconds);
    }

    /**
     * Returns a string representation of the UserScore object, suitable for display
     * in the achievements list and for saving to a file.
     * The format used for saving will be: "username,scorePercentage,timeTakenSeconds,maxStreak,dateTime"
     * @return A formatted string representing the UserScore.
     */
    @Override
    public String toString() {
        // Format the date/time for consistent saving
        String formattedDateTime = attemptDateTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        return String.format("%s,%d,%d,%d,%s",
                username, scorePercentage, timeTakenSeconds, maxStreak, formattedDateTime);
    }

    /**
     * Creates a UserScore object from a comma-separated string (e.g., loaded from file).
     * @param line The string line to parse.
     * @return A new UserScore object.
     * @throws IllegalArgumentException If the line format is incorrect.
     */
    public static UserScore fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length != 5) {
            throw new IllegalArgumentException("Invalid UserScore string format: " + line);
        }
        try {
            String username = parts[0];
            int scorePercentage = Integer.parseInt(parts[1]);
            long timeTakenSeconds = Long.parseLong(parts[2]);
            int maxStreak = Integer.parseInt(parts[3]);
            String dateTimeString = parts[4];
            return new UserScore(username, scorePercentage, timeTakenSeconds, maxStreak, dateTimeString);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in UserScore string: " + line, e);
        }
    }
}
