import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class IDCardSystem extends JFrame {
    private CardLayout cardLayout;
    private JPanel cardPanel;

    private JTextField loginEmailField;
    private JPasswordField loginPasswordField;

    private JTextField registerNameField;
    private JTextField registerEmailField;
    private JPasswordField registerPasswordField;
    private JTextField registerPhoneField;

    private static HashMap<String, UserData> registeredUsers = new HashMap<>();

    private static class UserData {
        String name, email, password, phone;
        UserData(String name, String email, String password, String phone) {
            this.name = name;
            this.email = email;
            this.password = password;
            this.phone = phone;
        }
    }

    public IDCardSystem() {
        setTitle("ID Card Generator System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1200, 800); 
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        cardPanel.add(createHomePanel(), "home");
        cardPanel.add(createLoginPanel(), "login");
        cardPanel.add(createRegisterPanel(), "register");

        add(cardPanel);
        cardLayout.show(cardPanel, "home");
    }

    private JPanel createHomePanel() {
        JPanel panel = new BackgroundPanel("background.jpg");
        panel.setLayout(null);

        JLabel leftLogo = new JLabel(new ImageIcon("leftLogo.png"));
        leftLogo.setBounds(40, 30, 160, 160);
        panel.add(leftLogo);

        JLabel rightLogo = new JLabel(new ImageIcon("rightLogo.png"));
        rightLogo.setBounds(1000, 30, 160, 160);
        panel.add(rightLogo);

        JLabel title = new JLabel("ID Card Generator System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 38));
        title.setForeground(new Color(50, 60, 200));
        title.setBounds(330, 70, 700, 60);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setBorder(BorderFactory.createEmptyBorder());
        panel.add(title);

        JButton loginBtn = createStyledButton("Login", new Color(0, 102, 204));
        loginBtn.setBounds(480, 240, 120, 50);
        loginBtn.addActionListener(e -> cardLayout.show(cardPanel, "login"));
        panel.add(loginBtn);

        JButton registerBtn = createStyledButton("Register", new Color(0, 102, 204));
        registerBtn.setBounds(620, 240, 120, 50);
        registerBtn.addActionListener(e -> cardLayout.show(cardPanel, "register"));
        panel.add(registerBtn);

        // Footer buttons
        JButton aboutUsBtn = createFooterButton("About Us");
        aboutUsBtn.setBounds(400, 700, 120, 30);
        aboutUsBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "This system is developed for generating student/faculty ID cards."));

        JButton contactBtn = createFooterButton("Contact Us");
        contactBtn.setBounds(540, 700, 120, 30);
        contactBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Contact: support@idgen.com | Phone: 123-456-7890"));

        JButton feedbackBtn = createFooterButton("Feedback");
        feedbackBtn.setBounds(680, 700, 120, 30);
        feedbackBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "We value your feedback. Please email us at feedback@idgen.com"));

        panel.add(aboutUsBtn);
        panel.add(contactBtn);
        panel.add(feedbackBtn);

        return panel;
    }

    private JPanel createLoginPanel() {
        JPanel panel = new BackgroundPanel("background.jpg");
        panel.setLayout(null);

        JPanel form = new JPanel();
        form.setLayout(null);
        form.setBackground(new Color(255, 255, 255, 230));
        form.setBounds(400, 220, 450, 300);
        panel.add(form);

        JLabel heading = new JLabel("Login");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 24));
        heading.setBounds(180, 10, 150, 30);
        form.add(heading);

        JLabel emailLbl = new JLabel("Email:");
        emailLbl.setBounds(60, 70, 100, 25);
        form.add(emailLbl);

        loginEmailField = new JTextField();
        loginEmailField.setBounds(160, 70, 220, 30);
        form.add(loginEmailField);

        JLabel passLbl = new JLabel("Password:");
        passLbl.setBounds(60, 130, 100, 25);
        form.add(passLbl);

        loginPasswordField = new JPasswordField();
        loginPasswordField.setBounds(160, 130, 220, 30);
        form.add(loginPasswordField);

        JButton loginBtn = createStyledButton("Login", new Color(50, 50, 50));
        loginBtn.setBounds(160, 200, 120, 40);
        loginBtn.addActionListener(e -> login());
        form.add(loginBtn);

        JButton homeBtn = createBackButton();
        homeBtn.setBounds(1050, 30, 100, 30);
        homeBtn.addActionListener(e -> cardLayout.show(cardPanel, "home"));
        panel.add(homeBtn);

        return panel;
    }

    private JPanel createRegisterPanel() {
        JPanel panel = new BackgroundPanel("background.jpg");
        panel.setLayout(null);

        JPanel form = new JPanel();
        form.setLayout(null);
        form.setBackground(new Color(255, 255, 255, 230));
        form.setBounds(400, 160, 450, 420);
        panel.add(form);

        JLabel heading = new JLabel("Register");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 24));
        heading.setBounds(170, 10, 150, 30);
        form.add(heading);

        JLabel nameLbl = new JLabel("Name:");
        nameLbl.setBounds(60, 70, 100, 25);
        form.add(nameLbl);

        registerNameField = new JTextField();
        registerNameField.setBounds(160, 70, 220, 30);
        form.add(registerNameField);

        JLabel emailLbl = new JLabel("Email:");
        emailLbl.setBounds(60, 130, 100, 25);
        form.add(emailLbl);

        registerEmailField = new JTextField();
        registerEmailField.setBounds(160, 130, 220, 30);
        form.add(registerEmailField);

        JLabel passLbl = new JLabel("Password:");
        passLbl.setBounds(60, 190, 100, 25);
        form.add(passLbl);

        registerPasswordField = new JPasswordField();
        registerPasswordField.setBounds(160, 190, 220, 30);
        form.add(registerPasswordField);

        JLabel phoneLbl = new JLabel("Phone:");
        phoneLbl.setBounds(60, 250, 100, 25);
        form.add(phoneLbl);

        registerPhoneField = new JTextField();
        registerPhoneField.setBounds(160, 250, 220, 30);
        form.add(registerPhoneField);

        JButton registerBtn = createStyledButton("Register", new Color(0, 102, 204));
        registerBtn.setBounds(160, 310, 120, 40);
        registerBtn.addActionListener(e -> register());
        form.add(registerBtn);

        JButton homeBtn = createBackButton();
        homeBtn.setBounds(1050, 30, 100, 30);
        homeBtn.addActionListener(e -> cardLayout.show(cardPanel, "home"));
        panel.add(homeBtn);

        return panel;
    }

    private void login() {
        String email = loginEmailField.getText().trim();
        String password = new String(loginPasswordField.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.", "Login Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        UserData user = registeredUsers.get(email);
        if (user != null && user.password.equals(password)) {
            JOptionPane.showMessageDialog(this, "Login successful!", "Welcome", JOptionPane.INFORMATION_MESSAGE);
            loginEmailField.setText("");
            loginPasswordField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials.", "Login Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void register() {
        String name = registerNameField.getText().trim();
        String email = registerEmailField.getText().trim();
        String password = new String(registerPasswordField.getPassword());
        String phone = registerPhoneField.getText().trim();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.", "Registration Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!email.contains("@") || !email.contains(".")) {
            JOptionPane.showMessageDialog(this, "Invalid email format.", "Registration Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!phone.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this, "Phone number must be 10 digits.", "Registration Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (registeredUsers.containsKey(email)) {
            JOptionPane.showMessageDialog(this, "User already registered.", "Registration Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        registeredUsers.put(email, new UserData(name, email, password, phone));
        JOptionPane.showMessageDialog(this, "Registration successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
        cardLayout.show(cardPanel, "login");

        registerNameField.setText("");
        registerEmailField.setText("");
        registerPasswordField.setText("");
        registerPhoneField.setText("");
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2, true));
        return btn;
    }

    private JButton createFooterButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(240, 240, 240));
        btn.setForeground(Color.DARK_GRAY);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        return btn;
    }

    private JButton createBackButton() {
        JButton btn = new JButton("Home");
        btn.setBackground(Color.WHITE);
        btn.setForeground(Color.BLACK);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        return btn;
    }

    class BackgroundPanel extends JPanel {
        private Image bgImage;

        BackgroundPanel(String path) {
            try {
                bgImage = new ImageIcon(path).getImage();
            } catch (Exception e) {
                bgImage = null;
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (bgImage != null) {
                g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new IDCardSystem().setVisible(true));
    }
}
