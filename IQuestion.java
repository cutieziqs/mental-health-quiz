//interface defines the basic structure for all question types
// Creator: Chemmyline
// Tester: Shahrul Mazlan
public interface IQuestion {
    String getQuestionText();
    java.util.List<String> getOptions();    // Returns a list of answer options
    boolean isCorrect(String answer);   // Checks if the given answer is correct
}
