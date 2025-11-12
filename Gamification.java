// Gamification.java
// Creator: Shahrul Mazlan
// Tester: Haziq

interface IGamification {
    void incrementPoints();
    void incrementStreak();
    void resetStreak();
    void startTimer();
    void endTimer();
    long getTimeElapsed();
    long getStartTime();
    int getPoints();
    int getStreakCount();
    int getMaxStreak();
    void reset();
}

public class Gamification implements IGamification {
    private int points = 0;
    private int streakCount = 0;
    private int maxStreak = 0;
    private long startTime;
    private long endTime;

    // Removed private static List<QuizAttempt> attemptHistory = new ArrayList<>();
    // This is now handled by UserDataManager for persistence

    @Override
    public void incrementPoints() {
        points++;
    }

    @Override
    public void incrementStreak() {
        streakCount++;
        if (streakCount > maxStreak) {
            maxStreak = streakCount;
        }
    }

    @Override
    public void resetStreak() {
        streakCount = 0;
    }

    @Override
    public void startTimer() {
        startTime = System.currentTimeMillis();
    }

    @Override
    public void endTimer() {
        endTime = System.currentTimeMillis();
    }

    @Override
    public long getTimeElapsed() {
        return (endTime - startTime) / 1000;
    }

    @Override
    public long getStartTime() {
        return startTime;
    }

    @Override
    public int getPoints() {
        return points;
    }

    @Override
    public int getStreakCount() {
        return streakCount;
    }

    @Override
    public int getMaxStreak() {
        return maxStreak;
    }

    @Override
    public void reset() {
        points = 0;
        streakCount = 0;
        maxStreak = 0;
        startTime = 0;
        endTime = 0;
    }

    // Removed recordAttempt and getAttemptHistory methods as they are no longer needed here.
    // UserDataManager will handle this functionality.
}

// The QuizAttempt class is no longer directly used in Gamification or QuizGUI for persistence.
// Its role is now fulfilled by UserScore for file storage.
// However, if QuizAttempt is used elsewhere for in-memory temporary tracking (e.g., within QuizGUI before saving),
// it might still be relevant. Based on the new design, UserScore replaces its persistence role.
// I will keep it here commented out, assuming UserScore fully replaces it for persistence.
/*
class QuizAttempt {
    String username;
    int scorePercentage;
    long timeTakenSeconds;
    int maxStreak;

    public QuizAttempt(String username, int score, long time, int streak) {
        this.username = username;
        this.scorePercentage = score;
        this.timeTakenSeconds = time;
        this.maxStreak = streak;
    }

    public String toString() {
        return username + " - Score: " + scorePercentage + "%, Time: " + timeTakenSeconds + "s, Max Streak: " + maxStreak;
    }
}
*/
