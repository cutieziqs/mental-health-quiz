/**
 * LearningModuleGUI is the graphical interface for displaying content pages
 * from a LearningModule instance. It renders title, text (bold/italic/plain),
 * and image, and allows user navigation through previous/next buttons.
 * Creator： Yap Sin Er
 * Tester： Chemmyline
 */
import java.awt.*;
import javax.swing.*;

public class LearningModuleGUI extends JFrame {
    // Backend logic handler that provides content pages
    private LearningModule module;

    // GUI components for displaying content
    private JLabel titleLabel;
    private JTextPane boldTextPane;
    private JTextPane italicTextPane;
    private JTextPane plainTextPane;
    private JLabel imageLabel;

    // Navigation buttons
    private JButton prevButton;
    private JButton nextButton;
    private JButton backButton;

    public LearningModuleGUI(LearningModule module, JFrame mainPage) {
        this.module = module;
        try {// Apply system look and feel for native styling
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("Learning Module");
        setSize(460, 710);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        //set window icon
        ImageIcon icon = new ImageIcon("Resources/logo.png");
        setIconImage(icon.getImage());

        //Title label displayed at the top
        titleLabel = new JLabel("Title", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(titleLabel, BorderLayout.NORTH);

        // Center panel to hold text and image areas
        JPanel panelCenter = new JPanel();
        panelCenter.setLayout(new BoxLayout(panelCenter, BoxLayout.Y_AXIS));
        panelCenter.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelCenter.setBackground(Color.pink);

        //different fontTextPane
        boldTextPane = createWrappedTextPane(new Font("Arial", Font.BOLD, 18));
        italicTextPane = createWrappedTextPane(new Font("Arial", Font.ITALIC, 18));
        plainTextPane = createWrappedTextPane(new Font("Arial", Font.PLAIN, 18));

        panelCenter.add(boldTextPane);
        panelCenter.add(Box.createVerticalStrut(10));
        panelCenter.add(italicTextPane);
        panelCenter.add(Box.createVerticalStrut(15));
        panelCenter.add(plainTextPane);
        panelCenter.add(Box.createVerticalStrut(10));

        //image display area
        imageLabel = new JLabel();
        imageLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        imageLabel.setHorizontalAlignment(SwingConstants.LEFT);
        panelCenter.add(imageLabel);

        //scrollable 
        JScrollPane scrollPane = new JScrollPane(panelCenter);
        scrollPane.setBorder(null);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // Smooth scroll
        add(scrollPane, BorderLayout.CENTER);

        //JButton Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        prevButton = new JButton("Previous");
        backButton = new JButton("Back to Main Page");
        nextButton = new JButton("Next");
        buttonPanel.add(prevButton);
        buttonPanel.add(backButton);
        buttonPanel.add(nextButton);
        add(buttonPanel, BorderLayout.SOUTH);

        //Action for previous page
        prevButton.addActionListener(e -> {
            try {
                module.previousPage();
                updatePageContent();
            } catch (PageOutOfBoundsException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Navigation Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        //Action: next pages
        nextButton.addActionListener(e -> {
            try {
                module.nextPage();
                updatePageContent();
            } catch (PageOutOfBoundsException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Navigation Error", JOptionPane.WARNING_MESSAGE);
            }
        });

        //Action for back to main menu
        backButton.addActionListener(e -> {
            AudioSONG.stopAudio();     // Stop any playing audio
            this.dispose();            // Close this window
            mainPage.setVisible(true); // Show the main page again
        });

        updatePageContent();
        setVisible(true);
    }

    private JTextPane createWrappedTextPane(Font font) {
        JTextPane textPane = new JTextPane();
        textPane.setFont(font);
        textPane.setContentType("text/plain");
        textPane.setEditable(false);
        textPane.setOpaque(false);
        textPane.setBorder(null);
        textPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        textPane.setMaximumSize(new Dimension(400, Integer.MAX_VALUE));
        return textPane;
    }

    private void updatePageContent() {
        AudioSONG.stopAudio();
        PageContent page = module.getAllPages()[module.getCurrentPageIndex()];

        titleLabel.setText((module.getCurrentPageIndex() + 1) + ". " + page.getTitle());

        boldTextPane.setText(safeString(page.getTextContentBold()));
        italicTextPane.setText(safeString(page.getTextContentItalic()));
        plainTextPane.setText(safeString(page.getTextContentPlain()));

        try {
            String imageUrl = page.getImageURL();
            if (imageUrl != null && !imageUrl.trim().isEmpty() && !imageUrl.equalsIgnoreCase("null")) {
                imageLabel.setIcon(new ImageIcon(imageUrl));
            } else {
                imageLabel.setIcon(null);
            }
        } catch (Exception e) {
            titleLabel.setText("Error");
            boldTextPane.setText("");
            italicTextPane.setText("");
            plainTextPane.setText(e.getMessage());
            imageLabel.setIcon(null);
        }
        String SONG = page.getAudioURL();
        if (SONG != null && !SONG.trim().isEmpty() && !SONG.equalsIgnoreCase("null")) {
            AudioSONG.playAudio("Resources/" + SONG);
        }
    }

    private String safeString(String str) {
        return (str == null || str.equalsIgnoreCase("null")) ? "" : str;
    }
}
