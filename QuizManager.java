// Creator: Chemmyline
// Tester: Shahrul Mazlan
import java.util.ArrayList;
import java.util.List;

public class QuizManager {
    private List<IQuestion> questions = new ArrayList<>();
    private int currentIndex = 0;
    private int score = 0;

    // Constructor - load all questions
    public QuizManager() {
        loadQuestions();
    }

    // Get the next question in the list
    public IQuestion getNextQuestion() {
        if (currentIndex < questions.size()) {
            return questions.get(currentIndex++);
        }
        return null;
    }

    // Check if the user's answer is correct
    public boolean submitAnswer(String answer) {
        IQuestion q = questions.get(currentIndex - 1);
        if (q.isCorrect(answer)) {
            score++;
            return true;
        }
        return false;
    }

    // Get the current score
    public int getScore() {
        return score;
    }

    // Get total number of questions
    public int getTotalQuestions() {
        return questions.size();
    }

    // Give feedback based on score
    public String getMotivation() {
        int percent = (int)(((double) score / questions.size()) * 100);
        if (percent >= 80) return "Outstanding!";
        else if (percent >= 60) return "That’s good!";
        else if (percent >= 40) return "Good try!";
        else if (percent >= 20) return "You can do better!";
        else return "Don’t give up!";
    }

    // Restart the quiz
    public void reset() {
    currentIndex = 0;
    score = 0;
    questions.clear();
    loadQuestions(); 
    }

    private void loadQuestions() {
        questions.add(new MCQ("What is the definition of mental health according to WHO?",
                List.of("a) A state of emotional well-being", "b) A state of mental well-being that enables people to cope with life stresses", "c) A state of happiness", "d) A state of physical health"), "b) A state of mental well-being that enables people to cope with life stresses"));

        questions.add(new MCQ("Which of the following is true about emotional well-being?",
                List.of("a) It only involves managing difficulties", "b) It includes nurturing joy and self-awareness", "c) It involves completely avoiding stress", "d) It is unrelated to mental health"), "b) It includes nurturing joy and self-awareness"));

        questions.add(new MCQ("What is the first step toward healing from mental health challenges?",
                List.of("a) Seeking therapy", "b) Recognizing the issue", "c) Starting medication", "d) Isolating oneself"), "b) Recognizing the issue"));

        questions.add(new MCQ("Which of these is NOT a stress management technique?",
                List.of("a) Pause and breathe", "b) Moving your body", "c) Ignoring stress", "d) Scheduling worry time"), "c) Ignoring stress"));

        questions.add(new MCQ("What is the recommended amount of sleep to help with anxiety?",
                List.of("a) 4-5 hours", "b) 7-9 hours", "c) 10-12 hours", "d) 3-4 hours"), "b) 7-9 hours"));

        questions.add(new MCQ("Which of the following foods can boost mood?",
                List.of("a) Processed sugars", "b) Omega-3s and probiotics", "c) Fast food", "d) Caffeine"), "b) Omega-3s and probiotics"));

        questions.add(new MCQ("What should you do when asking for help from others?",
                List.of("a) Be vague and general", "b) Be specific about what help you need", "c) Ask only in emergencies", "d) Avoid asking for help altogether"), "b) Be specific about what help you need"));

        questions.add(new MCQ("Which myth is true about mental health?",
                List.of("a) \"Mental health struggles mean you're weak.\"", "b) \"Therapy is only for 'serious' problems.\"", "c) \"You can just 'snap out of it.'\"", "d) None of the above"), "d) None of the above"));

        questions.add(new MCQ("When is it a good time to seek help for mental health?",
                List.of("a) When you feel persistently sad for more than 2 weeks", "b) When you feel happy", "c) When you only have minor stress", "d) When you haven’t been working"), "a) When you feel persistently sad for more than 2 weeks"));

        questions.add(new MCQ("What is one option for immediate mental health relief in Malaysia?",
                List.of("a) Local general practitioners", "b) Befrienders KL (03-7627 2929)", "c) Talian Kasih (15999)", "d) Both b and c"), "d) Both b and c"));

        // True/False
        questions.add(new ToF("Mental health challenges are a human experience, not a sign of weakness.", true));
        questions.add(new ToF("You need to have a \"serious\" mental health problem to go for therapy.", false));
        questions.add(new ToF("It's not necessary to ask for help from others during tough times.", false));
        questions.add(new ToF("Exercise can lower stress hormones in the body.", true));
        questions.add(new ToF("Reframing negative thoughts is a helpful coping technique.", true));
        questions.add(new ToF("It is recommended to ignore negative thoughts and let them pass without addressing them.", false));
        questions.add(new ToF("Sleep and nutrition are linked to emotional well-being and mental health.", true));
        questions.add(new ToF("Everyone experiences mental health challenges at some point in their lives.", true));
        questions.add(new ToF("Seeking therapy for mental health is a sign of weakness.", false));
        questions.add(new ToF("If you feel continuously sad or angry for more than 2 weeks, it may be a sign to seek professional help.", true));
    }
}
