/**
 * MainPageGUI is the welcome screen of the app.
 * It displays buttons for navigating to Learning Content and Quiz modules.
 * This class serves as the user’s entry point into the learning system or quiz system.
 * Creator： Yap Sin Er
 * Tester： Chemmyline
 */
import java.awt.*;
import javax.swing.*;

public class MainPageGUI extends JFrame {

    public MainPageGUI(LearningModule module) {
        setTitle("Welcome");
        setSize(460, 710);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        // Title label
        JLabel welcomeLabel = new JLabel("Welcome", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 45));
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
        add(welcomeLabel, BorderLayout.NORTH);

        // Create a center panel with BoxLayout
        // Panel for arranging content buttons vertically
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(Color.PINK);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(60, 60, 60, 60));


        // Welcome image
        ImageIcon imageIcon = new ImageIcon("Resources/welcomePage.jpg"); // Load image
        Image scaledImage = imageIcon.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(scaledImage);
        JLabel imageLabel = new JLabel(resizedIcon);
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(imageLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10))); // space below image

        // Button that opens the LearningModule GUI when clicked
        JButton learningButton = new JButton("Learning Content");
        learningButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        learningButton.setFont(new Font("Arial", Font.PLAIN, 20));
        learningButton.setMaximumSize(new Dimension(200, 40)); // Fix size

        // Add spacing
        centerPanel.add(Box.createVerticalGlue());
        centerPanel.add(learningButton);
        centerPanel.add(Box.createVerticalStrut(20)); // Space between buttons

        // Button that opens the Quiz GUI when clicked
        JButton quizButton = new JButton("Quiz");
        quizButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        quizButton.setFont(new Font("Arial", Font.PLAIN, 20));
        quizButton.setMaximumSize(new Dimension(200, 40));

        centerPanel.add(quizButton);
        centerPanel.add(Box.createVerticalGlue());

        // Button Actions
        learningButton.addActionListener(e -> {
            setVisible(false); // hides main page
            module.reset(); 
            new LearningModuleGUI(module, this); // pass reference for return
        });

        quizButton.addActionListener(e -> {
            setVisible(false); // hide MainPageGUI instead of disposing
            new QuizGUI(this); // pass this frame to QuizGUI
        });

        add(centerPanel, BorderLayout.CENTER);
        setVisible(true);
    }
}
