// Creator: Chemmyline
// Tester: Shahrul Mazlan
import java.util.Arrays;
import java.util.List;

public class ToF extends AbstractQuestion {
    private boolean correctAnswer;

     // Constructor to set the question text and the correct answer
    public ToF(String questionText, boolean correctAnswer) {
        super(questionText); // Call to the superclass constructor
        this.correctAnswer = correctAnswer;
    }

    // Return the list of answer options: "True" and "False"
    @Override
    public List<String> getOptions() {
        return Arrays.asList("True", "False");
    }

    // Check if the given answer is correct
    @Override
    public boolean isCorrect(String answer) {
        return Boolean.parseBoolean(answer.toLowerCase()) == correctAnswer;
    }
}
