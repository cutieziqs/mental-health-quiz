/**
 * QuizGUI handles the graphical user interface for the Mental Health Quiz.
 * It manages the quiz flow, including displaying questions (both MCQs and True/False),
 * capturing user responses, displaying feedback, tracking performance with gamification,
 * and showing final results with achievements.
 *
 * Key Features:
 * - Dynamic rendering of MCQ and True/False questions.
 * - Real-time gamification (points, streaks, timer).
 * - Personalized experience with user name input.
 * - Displays past attempts and motivational messages.
 * - **Persistence for quiz scores using UserDataManager.**
 * - **Displays achievements in ranked order.**
 * Creator: CHEMMYLINE DAYMON (original), (Haziq - modifications for persistence and ranking), (Mazlan - modifications for gamification and attempt tracking)
 * Tester : Shahrul Mazlan
 */

import java.awt.*;
import java.util.Collections; // For sorting
import java.util.List;
import javax.swing.*;

public class QuizGUI {
    private JFrame frame;
    private JTextArea questionLabel;
    private JRadioButton[] options;
    private JButton trueButton, falseButton;
    private ButtonGroup buttonGroup;
    private JButton submitButton; // Removed tryAgainButton from class scope, now local to showResult
    private JLabel feedbackLabel;
    private JLabel pointsLabel, streakLabel, timerLabel, streakMessageLabel, pageLabel;
    private QuizManager quizManager;
    private int questionCount = 0;
    private IQuestion currentQuestion;
    private Gamification gamification;
    private javax.swing.Timer timer;
    private static String username = null;
    private JButton backToMenuButton;

    // Instance of UserDataManager for score persistence
    private UserDataManager userDataManager;

    private JFrame mainPage;

    public QuizGUI(JFrame mainPage) {
        this.mainPage = mainPage;
        quizManager = new QuizManager();
        gamification = new Gamification();
        userDataManager = new UserDataManager(); // Initialize data manager

        frame = new JFrame("Mental Health Quiz");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(460, 710);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null); // Center the frame

        try { // Apply system look and feel for native styling
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Set window icon
        ImageIcon icon = new ImageIcon("Resources/logo.png");
        if (new java.io.File("Resources/logo.png").exists()) {
             frame.setIconImage(icon.getImage());
        }


        showStartPage();
        frame.setVisible(true);
    }

    private void showStartPage() {
        JPanel startPanel = new JPanel();
        startPanel.setLayout(new BoxLayout(startPanel, BoxLayout.Y_AXIS));
        startPanel.setBorder(BorderFactory.createEmptyBorder(100, 100, 100, 100));
        startPanel.setBackground(new Color(245, 250, 255)); // Light background

        JTextArea title = new JTextArea("Welcome to the Mental Health Quiz");
        title.setWrapStyleWord(true);
        title.setLineWrap(true);
        title.setEditable(false);
        title.setOpaque(false);
        title.setFocusable(false);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setMaximumSize(new Dimension(400, 80));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        startPanel.add(title);
        startPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Image
        JPanel panel = new JPanel();
        panel.setOpaque(false); // Make panel transparent
        ImageIcon imageIcon = new ImageIcon("Resources/quizPic.png");
        if (new java.io.File("Resources/quizPic.png").exists()) {
            Image scaledImage = imageIcon.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
            ImageIcon resizedIcon = new ImageIcon(scaledImage);
            JLabel imageLabel = new JLabel(resizedIcon);
            imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(Box.createRigidArea(new Dimension(0, 10)));
            panel.add(imageLabel);
            startPanel.add(panel);
        }


        // === Only show input if name is not yet set ===
        if (username == null || username.trim().isEmpty()) { // Also check for empty string
            JPanel namePanel = new JPanel();
            namePanel.setLayout(new BoxLayout(namePanel, BoxLayout.X_AXIS));
            namePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
            namePanel.setMaximumSize(new Dimension(300, 30));
            namePanel.setOpaque(false); // Make panel transparent

            JLabel nameLabel = new JLabel("Enter your name: ");
            nameLabel.setFont(new Font("Arial", Font.PLAIN, 16));
            JTextField nameField = new JTextField();
            nameField.setMaximumSize(new Dimension(200, 30));

            namePanel.add(nameLabel);
            namePanel.add(Box.createRigidArea(new Dimension(10, 0)));
            namePanel.add(nameField);

            startPanel.add(namePanel);
            startPanel.add(Box.createRigidArea(new Dimension(0, 10)));

            JButton startButton = new JButton("Start Quiz");
            startButton.setFont(new Font("Arial", Font.PLAIN, 18));
            startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            startButton.setBackground(new Color(100, 180, 255)); // Blue button
            startButton.setForeground(Color.BLACK); // Changed to BLACK
            startButton.setFocusPainted(false);
            startButton.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(70, 150, 220), 1),
                    BorderFactory.createEmptyBorder(10, 20, 10, 20)));


            startButton.addActionListener(e -> {
                String input = nameField.getText().trim();
                if (input.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter your name to proceed.");
                } else {
                    username = input;
                    frame.getContentPane().removeAll();
                    initializeQuizUI();
                    frame.revalidate();
                    frame.repaint();
                }
            });

            startPanel.add(startButton);
        } else {
            // If username is already set, just show "Start Quiz"
            JLabel welcomeBackLabel = new JLabel("Welcome back, " + username + "!");
            welcomeBackLabel.setFont(new Font("Arial", Font.ITALIC, 16));
            welcomeBackLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            startPanel.add(welcomeBackLabel);
            startPanel.add(Box.createRigidArea(new Dimension(0, 10)));

            JButton startButton = new JButton("Start Quiz");
            startButton.setFont(new Font("Arial", Font.PLAIN, 18));
            startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            startButton.setBackground(new Color(100, 180, 255)); // Blue button
            startButton.setForeground(Color.BLACK); // Changed to BLACK
            startButton.setFocusPainted(false);
            startButton.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(70, 150, 220), 1),
                    BorderFactory.createEmptyBorder(10, 20, 10, 20)));
            startButton.addActionListener(e -> {
                frame.getContentPane().removeAll();
                initializeQuizUI();
                frame.revalidate();
                frame.repaint();
            });
            startPanel.add(startButton);
        }

        JButton achievementButton = new JButton("Achievements");
        achievementButton.setFont(new Font("Arial", Font.PLAIN, 18));
        achievementButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        achievementButton.setBackground(new Color(100, 180, 255)); // Blue button
        achievementButton.setForeground(Color.BLACK); // Changed to BLACK
        achievementButton.setFocusPainted(false);
        achievementButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 150, 220), 1),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        achievementButton.addActionListener(e -> showAchievementPage());

        startPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        startPanel.add(achievementButton);

        // Back to Main Menu Button
        JButton backToMainButton = new JButton("Back to Main Menu");
        backToMainButton.setFont(new Font("Arial", Font.PLAIN, 18));
        backToMainButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backToMainButton.setBackground(new Color(255, 100, 100)); // Red button
        backToMainButton.setForeground(Color.BLACK); // Changed to BLACK
        backToMainButton.setFocusPainted(false);
        backToMainButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 70, 70), 1),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        backToMainButton.addActionListener(e -> {
            frame.dispose();               // Close the quiz window
            mainPage.setVisible(true);   // Reopen the main page
        });
        startPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        startPanel.add(backToMainButton);


        frame.setContentPane(startPanel);
        frame.revalidate();
    }

    private void showAchievementPage() {
        JPanel achievementPanel = new JPanel();
        achievementPanel.setLayout(new BoxLayout(achievementPanel, BoxLayout.Y_AXIS));
        achievementPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        achievementPanel.setBackground(new Color(245, 250, 255)); // Light background

        JLabel title = new JLabel("Past Quiz Attempts (Ranked)");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        achievementPanel.add(title);
        achievementPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        List<UserScore> allAttempts = userDataManager.loadScores();
        // Sort the attempts using the compareTo method defined in UserScore
        Collections.sort(allAttempts);

        if (allAttempts.isEmpty()) {
            JLabel noData = new JLabel("No attempts yet. Complete a quiz to see your scores!");
            noData.setAlignmentX(Component.CENTER_ALIGNMENT);
            noData.setFont(new Font("Arial", Font.PLAIN, 14));
            achievementPanel.add(noData);
        } else {
            // Use a JScrollPane for potentially many achievements
            JPanel scoresListPanel = new JPanel();
            scoresListPanel.setLayout(new BoxLayout(scoresListPanel, BoxLayout.Y_AXIS));
            scoresListPanel.setOpaque(false);

            int rank = 1;
            for (UserScore attempt : allAttempts) {
                // Display rank, username, score, time, and streak
                JLabel label = new JLabel(String.format("#%d - %s | Score: %d%% | Time: %d s | Streak: %d",
                        rank, attempt.getUsername(), attempt.getScorePercentage(),
                        attempt.getTimeTakenSeconds(), attempt.getMaxStreak()));
                label.setFont(new Font("Arial", Font.PLAIN, 14));
                label.setAlignmentX(Component.LEFT_ALIGNMENT);
                scoresListPanel.add(label);
                scoresListPanel.add(Box.createRigidArea(new Dimension(0, 5)));
                rank++;
            }
            JScrollPane scrollPane = new JScrollPane(scoresListPanel);
            scrollPane.setPreferredSize(new Dimension(400, 400)); // Fixed size for scroll pane
            scrollPane.setBorder(BorderFactory.createEmptyBorder()); // No border for scrollpane
            scrollPane.getVerticalScrollBar().setUnitIncrement(16); // Smooth scrolling
            achievementPanel.add(scrollPane);
        }

        JButton backButton = new JButton("Back");
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.setFont(new Font("Arial", Font.PLAIN, 18));
        backButton.setBackground(new Color(100, 180, 255)); // Blue button
        backButton.setForeground(Color.BLACK); // Changed to BLACK
        backButton.setFocusPainted(false);
        backButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 150, 220), 1),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        backButton.addActionListener(e -> showStartPage());
        achievementPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        achievementPanel.add(backButton);

        frame.setContentPane(achievementPanel);
        frame.revalidate();
        frame.repaint();
    }

    private void initializeQuizUI() {
        quizManager.reset();
        gamification = new Gamification();
        gamification.startTimer();
        questionCount = 0;

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // ===== Top Gamification Bar =====
        JPanel topBar = new JPanel(new GridLayout(1, 3, 10, 0));
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        topBar.setBackground(new Color(230, 240, 250)); // Light blue bar

        pointsLabel = new JLabel("Points: 0", SwingConstants.CENTER);
        streakLabel = new JLabel("Streak: 0", SwingConstants.CENTER);
        timerLabel = new JLabel("Time: 0s", SwingConstants.CENTER);

        pointsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        streakLabel.setFont(new Font("Arial", Font.BOLD, 16));
        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));


        topBar.add(pointsLabel);
        topBar.add(streakLabel);
        topBar.add(timerLabel);
        panel.add(topBar, BorderLayout.NORTH);

        // ===== Main Question Panel =====
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        centerPanel.setBackground(new Color(245, 250, 255)); // Light background

        pageLabel = new JLabel("Page: 0/0");
        pageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        pageLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        centerPanel.add(pageLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        questionLabel = new JTextArea("Question text will go here");
        questionLabel.setFont(new Font("Arial", Font.BOLD, 18));
        questionLabel.setWrapStyleWord(true);
        questionLabel.setLineWrap(true);
        questionLabel.setOpaque(false);
        questionLabel.setEditable(false);
        questionLabel.setFocusable(false);
        questionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        questionLabel.setMaximumSize(new Dimension(800, 60));
        centerPanel.add(questionLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // ===== Option Buttons =====
        JPanel optionsPanel = new JPanel();
        optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.Y_AXIS));
        optionsPanel.setOpaque(false);

        options = new JRadioButton[4];
        buttonGroup = new ButtonGroup();

        for (int i = 0; i < options.length; i++) {
            options[i] = new JRadioButton();
            options[i].setFont(new Font("Arial", Font.PLAIN, 16));
            options[i].setAlignmentX(Component.CENTER_ALIGNMENT);
            options[i].setMaximumSize(new Dimension(600, 80));
            options[i].setBackground(new Color(240, 240, 240));
            options[i].setFocusPainted(false);
            options[i].setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            buttonGroup.add(options[i]);
            optionsPanel.add(options[i]);
            optionsPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }
        centerPanel.add(optionsPanel);

        // ===== True/False Buttons =====
        JPanel tfPanel = new JPanel();
        tfPanel.setOpaque(false);
        trueButton = new JButton("True");
        falseButton = new JButton("False");

        trueButton.setPreferredSize(new Dimension(120, 40));
        falseButton.setPreferredSize(new Dimension(120, 40));
        trueButton.setFont(new Font("Arial", Font.PLAIN, 14));
        falseButton.setFont(new Font("Arial", Font.PLAIN, 14));
        trueButton.setBackground(new Color(150, 250, 150)); // Greenish
        falseButton.setBackground(new Color(250, 150, 150)); // Reddish
        trueButton.setForeground(Color.BLACK);
        falseButton.setForeground(Color.BLACK);
        trueButton.setFocusPainted(false);
        falseButton.setFocusPainted(false);
        trueButton.setBorder(BorderFactory.createRaisedBevelBorder());
        falseButton.setBorder(BorderFactory.createRaisedBevelBorder());


        tfPanel.add(trueButton);
        tfPanel.add(Box.createRigidArea(new Dimension(20, 0)));
        tfPanel.add(falseButton);

        centerPanel.add(tfPanel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        // Submit Button
        submitButton = new JButton("Submit");
        submitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        submitButton.setFont(new Font("Arial", Font.BOLD, 16));
        submitButton.setPreferredSize(new Dimension(150, 40));
        submitButton.setBackground(new Color(90, 200, 250)); // Light blue
        submitButton.setForeground(Color.BLACK); // Changed to BLACK
        submitButton.setFocusPainted(false);
        submitButton.setBorder(BorderFactory.createRaisedBevelBorder());

        centerPanel.add(submitButton);

        // Feedback Label
        feedbackLabel = new JLabel("");
        feedbackLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        feedbackLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        feedbackLabel.setForeground(Color.DARK_GRAY);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        centerPanel.add(feedbackLabel);

        // Streak Message Label
        streakMessageLabel = new JLabel("");
        streakMessageLabel.setFont(new Font("Arial", Font.BOLD, 14));
        streakMessageLabel.setForeground(Color.BLUE);
        streakMessageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(streakMessageLabel);

        panel.add(centerPanel, BorderLayout.CENTER);
        frame.setContentPane(panel);
        frame.revalidate();
        frame.repaint();

        startUITimer(); // start the timer
        loadNextQuestion();

        // Submit MCQ & True/False Answer
        submitButton.addActionListener(e -> handleMCQAnswer());
        trueButton.addActionListener(e -> handleToFAnswer("True"));
        falseButton.addActionListener(e -> handleToFAnswer("False"));
    }

    private void startUITimer() {
        if (timer != null) {
            timer.stop(); // Stop any existing timer before starting a new one
        }
        timer = new javax.swing.Timer(1000, e -> {
            long elapsed = (System.currentTimeMillis() - gamification.getStartTime()) / 1000;
            timerLabel.setText("Time: " + elapsed + " s");
        });
        timer.start();
    }

    private void loadNextQuestion() {
        currentQuestion = quizManager.getNextQuestion();
        if (currentQuestion == null) {
            gamification.endTimer(); // End timer when no more questions
            if (timer != null) {
                timer.stop();
            }
            showResult(); // Show results if all questions answered
            return;
        }

        questionLabel.setText("Q" + (questionCount + 1) + ": " + currentQuestion.getQuestionText());
        int total = quizManager.getTotalQuestions();
        pageLabel.setText("Page: " + (questionCount + 1) + "/" + total);

        java.util.List<String> opts = currentQuestion.getOptions();

        // If True/False question, show True/False buttons
        if (opts.size() == 2 && opts.contains("True") && opts.contains("False")) {
            for (JRadioButton option : options) option.setVisible(false);
            trueButton.setVisible(true);
            falseButton.setVisible(true);
            submitButton.setVisible(false);

        } else {    // If MCQ question, show radio buttons
            buttonGroup.clearSelection();
            for (int i = 0; i < options.length; i++) {
                if (i < opts.size()) {
                    options[i].setText("<html><body style='width: 200px;'>" + opts.get(i) + "</body></html>");
                    options[i].setVisible(true);
                } else {
                    options[i].setVisible(false);
                }
                    options[i].setSelected(false);
            }
            trueButton.setVisible(false);
            falseButton.setVisible(false);
            submitButton.setVisible(true);
        }
        feedbackLabel.setText(""); // Clear previous feedback
        streakMessageLabel.setText(""); // Clear streak message
    }

    // Handle MCQ answer selection
    private void handleMCQAnswer() {
        String selected = null;
        for (JRadioButton option : options) {
            if (option.isVisible() && option.isSelected()) {
                selected = option.getText().replaceAll("\\<.*?\\>", ""); // Strip HTML tags
                break;
            }
        }

        // Show warning if no option selected
        if (selected == null) {
            JOptionPane.showMessageDialog(frame, "Please select an answer.");
            return;
        }
        processAnswer(selected);
    }

    // Handle True/False answer selection
    private void handleToFAnswer(String selected) {
        processAnswer(selected);
    }

    private void processAnswer(String selected) {
        boolean correct = currentQuestion.isCorrect(selected);
        if (correct) {
            gamification.incrementPoints();
            gamification.incrementStreak();
            feedbackLabel.setText("Correct Answer! 🎉");
            feedbackLabel.setForeground(new Color(40, 150, 40)); // Green for correct
            if (gamification.getStreakCount() > 0 && gamification.getStreakCount() % 3 == 0) {
                streakMessageLabel.setText("🔥 " + gamification.getStreakCount() + " Correct in a Row!");
            }
        } else {
            gamification.resetStreak();
            feedbackLabel.setText("Wrong Answer. The correct answer was: " + getCorrectAnswerDisplay(currentQuestion));
            feedbackLabel.setForeground(new Color(150, 40, 40)); // Red for wrong
            streakMessageLabel.setText("Streak Broken!");
        }


        pointsLabel.setText("Points: " + gamification.getPoints());
        streakLabel.setText("Streak: " + gamification.getStreakCount());


        quizManager.submitAnswer(selected);
        questionCount++;

        // Use a short timer to show feedback before loading next question
        javax.swing.Timer feedbackTimer = new javax.swing.Timer(1000, ev -> {
            if (questionCount >= quizManager.getTotalQuestions()) {
                gamification.endTimer();
                if (timer != null) {
                    timer.stop();
                }
                showResult();
            } else {
                loadNextQuestion();
            }
            ((javax.swing.Timer) ev.getSource()).stop(); // Stop this one-shot timer
        });
        feedbackTimer.setRepeats(false); // Make it a one-shot timer
        feedbackTimer.start();
    }

    // Helper to get correct answer for display
    private String getCorrectAnswerDisplay(IQuestion question) {
        if (question instanceof MCQ) {
            // Find the correct option text for MCQ
            MCQ mcq = (MCQ) question;
            for (String option : mcq.getOptions()) {
                if (mcq.isCorrect(option.replaceAll("\\<.*?\\>", ""))) {
                    return option.replaceAll("\\<.*?\\>", ""); // Strip HTML tags
                }
            }
        } else if (question instanceof ToF) {
            return String.valueOf(((ToF) question).isCorrect("True")); // Returns "true" or "false"
        }
        return "N/A";
    }


    // Final result view
    private void showResult() {
        frame.getContentPane().removeAll();
        frame.setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(new Color(245, 250, 255)); // Light background

        JLabel completionLabel = new JLabel("Quiz Completed!", SwingConstants.CENTER);
        completionLabel.setFont(new Font("Arial", Font.BOLD, 24));
        completionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(completionLabel);

        // Image icon on completion
        ImageIcon imageIcon = new ImageIcon("Resources/complete.png"); // Load image
        if (new java.io.File("Resources/complete.png").exists()) {
            Image scaledImage = imageIcon.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH); // Resize it (width, height)
            ImageIcon resizedIcon = new ImageIcon(scaledImage); // Wrap back into ImageIcon
            JLabel imageLabel = new JLabel(resizedIcon); // Use resized icon
            imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(Box.createRigidArea(new Dimension(0, 10))); // spacing
            panel.add(imageLabel);
        }

        // Show Score
        int score = quizManager.getScore();
        int percentage = (int) (((double) score / quizManager.getTotalQuestions()) * 100);

        // Create UserScore object and save it using UserDataManager
        UserScore userScore = new UserScore(username, percentage, gamification.getTimeElapsed(), gamification.getMaxStreak());
        userDataManager.saveScore(userScore);

        JLabel scoreLabel = new JLabel("Your score: " + percentage + "%");
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(scoreLabel);

        JLabel timeLabel = new JLabel("Time Taken: " + gamification.getTimeElapsed() + " seconds");
        timeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        timeLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(timeLabel);

        JLabel maxStreakLabel = new JLabel("Max Streak: " + gamification.getMaxStreak());
        maxStreakLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        maxStreakLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(maxStreakLabel);


        // Motivational Message
        JLabel motivationLabel = new JLabel(quizManager.getMotivation());
        motivationLabel.setFont(new Font("Arial", Font.BOLD, 14));
        motivationLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(motivationLabel);

        // Try Again Button
        JButton retryButton = new JButton("Try Again");
        retryButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        retryButton.setFont(new Font("Arial", Font.PLAIN, 18));
        retryButton.setBackground(new Color(100, 180, 255)); // Blue button
        retryButton.setForeground(Color.BLACK); // Changed to BLACK
        retryButton.setFocusPainted(false);
        retryButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 150, 220), 1),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        retryButton.addActionListener(e -> {
            frame.dispose();
            new QuizGUI(frame); // Restart quiz
        });

        // Main menu button
        backToMenuButton = new JButton("Back to Main Menu");
        backToMenuButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backToMenuButton.setFont(new Font("Arial", Font.PLAIN, 18));
        backToMenuButton.setBackground(new Color(255, 100, 100)); // Red button
        backToMenuButton.setForeground(Color.BLACK); // Changed to BLACK
        backToMenuButton.setFocusPainted(false);
        backToMenuButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 70, 70), 1),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        backToMenuButton.addActionListener(e -> {
            frame.dispose(); // Close the current quiz window
            new MainPageGUI(null); // Reopen main menu
        });

        JButton achievementButton = new JButton("View Achievements");
        achievementButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        achievementButton.setFont(new Font("Arial", Font.PLAIN, 18));
        achievementButton.setBackground(new Color(100, 180, 255)); // Blue button
        achievementButton.setForeground(Color.BLACK); // Changed to BLACK
        achievementButton.setFocusPainted(false);
        achievementButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 150, 220), 1),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        achievementButton.addActionListener(e -> showAchievementPage());

        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(retryButton);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(achievementButton);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(backToMenuButton);

        frame.add(panel, BorderLayout.CENTER);
        frame.revalidate();
        frame.repaint();
    }
}
