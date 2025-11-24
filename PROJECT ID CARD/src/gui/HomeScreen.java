package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class HomeScreen extends JPanel {
    private MainFrame frame;
    private Image backgroundImage;

    public HomeScreen(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout());

        // Load background image
        ImageIcon imageIcon = new ImageIcon("assets/background.jpg");
        if (imageIcon.getImageLoadStatus() == MediaTracker.COMPLETE) {
            this.backgroundImage = imageIcon.getImage();
        } else {
            this.backgroundImage = null;
            System.err.println("Error loading background image: assets/background.jpg");
        }

        // Create a panel to hold the background image and other components
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        backgroundPanel.setLayout(new BorderLayout());
        add(backgroundPanel, BorderLayout.CENTER);

        // ----------------- LEFT Panel with Logos -----------------
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setOpaque(false);
        leftPanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 20, 10));

        // Load and scale the left logo
        ImageIcon leftLogoIcon = new ImageIcon("assets/leftLogo.png");
        Image leftLogoImg = leftLogoIcon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH); // Small size
        JLabel leftLogo = new JLabel(new ImageIcon(leftLogoImg));
        leftLogo.setAlignmentX(Component.CENTER_ALIGNMENT);
        leftPanel.add(leftLogo);

        backgroundPanel.add(leftPanel, BorderLayout.WEST);

        // ----------------- RIGHT Vertical Buttons -----------------
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setOpaque(false);
        rightPanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 0, 20));

        JButton about = new JButton("About Us");
        JButton contactUs = new JButton("Contact Us");
        JButton feedback = new JButton("Feedback");

        styleSideButton(about, new Color(255, 167, 38));      // Orange
        styleSideButton(contactUs, new Color(142, 36, 170));  // Purple
        styleSideButton(feedback, new Color(211, 47, 47));    // Red

        rightPanel.add(about);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        rightPanel.add(contactUs);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        rightPanel.add(feedback);

        backgroundPanel.add(rightPanel, BorderLayout.EAST);

        // ----------------- CENTER Panel -----------------
        JPanel centerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Draw white shadow for the title
                Graphics2D g2 = (Graphics2D) g;
                g2.setFont(new Font("Serif", Font.BOLD, 48));
                String title = "ID Card Generator System";
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(title)) / 2;
                int y = 60;
                g2.setColor(Color.WHITE);
                g2.drawString(title, x + 3, y + 3); // Shadow
                g2.setColor(Color.BLACK);
                g2.drawString(title, x, y); // Main text
            }
        };
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(100, 0, 0, 0));

        // Add an empty label for spacing below the custom painted title
        centerPanel.add(Box.createRigidArea(new Dimension(0, 70)));

        // Login/Register Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        buttonPanel.setOpaque(false);

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");
        styleMainButton(loginBtn, new Color(142, 36, 170));   // Purple
        styleMainButton(registerBtn, new Color(255, 167, 38)); // Orange
        loginBtn.addActionListener((ActionEvent e) -> frame.showLoginForm());
        registerBtn.addActionListener((ActionEvent e) -> frame.showRegistrationForm());

        buttonPanel.add(loginBtn);
        buttonPanel.add(registerBtn);
        centerPanel.add(buttonPanel);

        backgroundPanel.add(centerPanel, BorderLayout.CENTER);

        // Adding action listeners for the buttons
        about.addActionListener((ActionEvent e) -> frame.showAboutUs());
        contactUs.addActionListener((ActionEvent e) -> frame.showContactUs());
        feedback.addActionListener((ActionEvent e) -> frame.showFeedback());
    }

    private void styleMainButton(JButton button, Color bgColor) {
        button.setFont(new Font("Arial", Font.BOLD, 22));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
    }

    private void styleSideButton(JButton button, Color bgColor) {
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(120, 30));
    }
}