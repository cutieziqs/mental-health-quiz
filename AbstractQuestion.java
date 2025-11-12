// Creator: Chemmyline
// Tester: Shahrul Mazlan
public abstract class AbstractQuestion implements IQuestion {
    protected String questionText;

    //initializes the question text
    public AbstractQuestion(String questionText) {
        this.questionText = questionText;
    }

    // Return the question text

    @Override
    public String getQuestionText() {
        return questionText;
    }
}
