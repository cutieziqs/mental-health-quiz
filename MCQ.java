// Creator: Chemmyline
// Tester: Shahrul Mazlan
import java.util.List;

public class MCQ extends AbstractQuestion {
    private List<String> options;
    private String correctAnswer;

    // Constructor: sets the question text, options, and correct answer
    public MCQ(String questionText, List<String> options, String correctAnswer) {
        super(questionText);
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    // Return the list of options to be displayed
    @Override
    public List<String> getOptions() {
        return options;
    }

     // Check if the user's answer matches the correct answer (case-insensitive)
    @Override
    public boolean isCorrect(String answer) {
        return correctAnswer.equalsIgnoreCase(answer);
    }
}
