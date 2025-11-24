package gui;

import javax.swing.*;
import java.awt.*;
import gui.HomeScreen;
import gui.LoginForm;
import gui.RegistrationForm;
import gui.IDCardGeneratorPanel;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private String loggedInUsername; // To store the logged-in user

    public MainFrame() {
        setTitle("ID Card Generator System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full screen
        setLocationRelativeTo(null); // Center the window

        // Initialize CardLayout and main panel
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Add screens to the mainPanel
        mainPanel.add(new HomeScreen(this), "home");
        mainPanel.add(new LoginForm(this), "login");
        mainPanel.add(new RegistrationForm(this), "register");

        // Set up the main frame with the panels
        add(mainPanel);
        showHomeScreen(); // Initially show the Home Screen
        setVisible(true);
    }

    // Method to show the Login Form
    public void showLoginForm() {
        cardLayout.show(mainPanel, "login");
    }

    // Method to show the Registration Form
    public void showRegistrationForm() {
        cardLayout.show(mainPanel, "register");
    }

    // Method to show the Home Screen
    public void showHomeScreen() {
        cardLayout.show(mainPanel, "home");
    }

    // Set logged-in username (called from LoginForm)
    public void setLoggedInUsername(String username) {
        this.loggedInUsername = username;
    }

    // Show the ID Card Generator Panel after login with user info
    public void showIDCardGenerator() {
        JPanel idCardPanel = new IDCardGeneratorPanel(loggedInUsername); // Pass the username
        mainPanel.add(idCardPanel, "idCard");
        cardLayout.show(mainPanel, "idCard");
    }

    // Show About Us section (centered content)
    public void showAboutUs() {
        String message = "<html><div style='text-align:center;'>"
            + "<b>Welcome to the ID Card Generator System.</b><br>"
            + "Generate professional student ID cards with ease.<br><br>"
            + "Our system provides a simple and efficient way to create, manage, and print student identification cards."
            + "</div></html>";
        JOptionPane.showMessageDialog(this, message, "About Us", JOptionPane.INFORMATION_MESSAGE);
    }

    // Show Feedback section
    public void showFeedback() {
        String feedback = JOptionPane.showInputDialog(this, "Please provide your feedback on the ID Card Generator System:");
        if (feedback != null && !feedback.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Thank you for your feedback!");
        } else {
            JOptionPane.showMessageDialog(this, "Feedback was not provided.");
        }
    }

    // Method to show Contact Us information
    public void showContactUs() {
        // Custom panel with rounded corners and background color
        JPanel contactPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(227, 242, 253)); // Light blue
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            }
        };
        contactPanel.setOpaque(false); // We'll paint the background ourselves
        contactPanel.setLayout(new BoxLayout(contactPanel, BoxLayout.Y_AXIS));
        contactPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Mentor Information Title (centered, attractive)
        JLabel mentorTitle = new JLabel("<html><u>GUIDED AND MENTORED BY</u></html>");
        mentorTitle.setFont(new Font("Arial", Font.BOLD, 22));
        mentorTitle.setForeground(new Color(21, 101, 192));
        mentorTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        contactPanel.add(mentorTitle);
        contactPanel.add(Box.createRigidArea(new Dimension(0, 5)));

        // Mentor Info with Picture
        contactPanel.add(createMentorPanel(
            "assets/sir.png",
            "Mr. K. RaviKanth",
            "B.Tech, M.Tech, (Ph.D.),FI2OR, UACEE, PMIFERP, LMIAENG, CSTA, IAO",
            "Assistant Professor, Department of CSE, SoE",
            "Coordinator/SPOC - Centre for Future Skills/ SIH/ Algorand Blockchain Club/ ICT Academy",
            "Aurora University"
        ));
        contactPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Developer Team Title (centered, attractive)
        JLabel devTeamTitle = new JLabel("<html><u>DEVELOPMENT TEAM</u></html>");
        devTeamTitle.setFont(new Font("Arial", Font.BOLD, 22));
        devTeamTitle.setForeground(new Color(21, 101, 192));
        devTeamTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        contactPanel.add(devTeamTitle);
        contactPanel.add(Box.createRigidArea(new Dimension(0,10)));

        // Developer 1
        contactPanel.add(createDeveloperPanel(
            "assets/saikumar.png",
            "P. sai kumar",
            "Team Lead Developer",
            "saikumar.p@aurora.edu.in",
            "+91 9876543299"
        ));
        contactPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        // Developer 2
        contactPanel.add(createDeveloperPanel(
            "assets/manisha.png",
            "M.Manisha",
            "Front end Developer",
            "manisha.mukkala@aurora.edu.in",
            "+91 7842794025"
        ));
        contactPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        // Developer 3
        contactPanel.add(createDeveloperPanel(
            "assets/swetha.png",
            "N.Swetha",
            "Backend Developer",
            "swetha.nalla@aurora.edu.in",
            "+91 9390479465"
        ));

        // Display the panel in a dialog
        JDialog contactDialog = new JDialog(this, "Contact Us", true);
        contactDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        // Add some padding around the contactPanel
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(new Color(0,0,0,0));
        wrapper.add(contactPanel);

        contactDialog.getContentPane().add(wrapper);
        contactDialog.getContentPane().setBackground(new Color(0,0,0,0));
        contactDialog.pack();
        contactDialog.setLocationRelativeTo(this);
        contactDialog.setVisible(true);
    }

    // Helper method to create a mentor panel with image and details
    private JPanel createMentorPanel(String imgPath, String name, String degree, String position, String coordinator, String university) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setOpaque(false);

        // Load and scale the image (bigger size for better visibility)
        ImageIcon icon = new ImageIcon(imgPath);
        Image img = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        JLabel picLabel = new JLabel(new ImageIcon(img));
        panel.add(picLabel);

        // Text details
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);
        textPanel.add(new JLabel(name));
        textPanel.add(new JLabel(degree));
        textPanel.add(new JLabel(position));
        textPanel.add(new JLabel(coordinator));
        textPanel.add(new JLabel(university));

        panel.add(textPanel);
        return panel;
    }

    // Helper method to create a developer panel with image and details
    private JPanel createDeveloperPanel(String imgPath, String name, String role, String email, String phone) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setOpaque(false);

        // Load and scale the image (bigger size for better visibility)
        ImageIcon icon = new ImageIcon(imgPath);
        Image img = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        JLabel picLabel = new JLabel(new ImageIcon(img));
        panel.add(picLabel);

        // Text details
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);
        textPanel.add(new JLabel(name));
        textPanel.add(new JLabel(role));
        textPanel.add(new JLabel(email));
        textPanel.add(new JLabel(phone));

        panel.add(textPanel);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainFrame::new);
    }
}