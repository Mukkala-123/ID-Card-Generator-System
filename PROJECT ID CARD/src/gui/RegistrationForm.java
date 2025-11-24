package gui;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.regex.Pattern;

public class RegistrationForm extends JPanel {
    public RegistrationForm(MainFrame frame) {
        setLayout(new BorderLayout());
        setBackground(new Color(232, 240, 254)); // Light blue background

        JLabel title = new JLabel("Register", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setForeground(new Color(56, 142, 60));
        add(title, BorderLayout.NORTH);

        // Custom panel for form with rounded corners and background
        JPanel form = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 230));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            }
        };
        form.setOpaque(false);
        form.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setFont(new Font("Arial", Font.BOLD, 20));
        form.add(phoneLabel, gbc);

        gbc.gridx = 1;
        JTextField phone = new JTextField(15);
        phone.setFont(new Font("Arial", Font.PLAIN, 18));
        form.add(phone, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 20));
        form.add(emailLabel, gbc);

        gbc.gridx = 1;
        JTextField email = new JTextField(15);
        email.setFont(new Font("Arial", Font.PLAIN, 18));
        form.add(email, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.BOLD, 20));
        form.add(userLabel, gbc);

        gbc.gridx = 1;
        JTextField username = new JTextField(15);
        username.setFont(new Font("Arial", Font.PLAIN, 18));
        form.add(username, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.BOLD, 20));
        form.add(passLabel, gbc);

        gbc.gridx = 1;
        JPasswordField password = new JPasswordField(15);
        password.setFont(new Font("Arial", Font.PLAIN, 18));
        form.add(password, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        buttonPanel.setOpaque(false);

        JButton register = new JButton("Register");
        register.setFont(new Font("Arial", Font.BOLD, 20));
        register.setBackground(new Color(56, 142, 60)); // Green
        register.setForeground(Color.WHITE);
        register.setFocusPainted(false);
        register.setCursor(new Cursor(Cursor.HAND_CURSOR));
        register.setPreferredSize(new Dimension(160, 45));

        JButton back = new JButton("Back");
        back.setFont(new Font("Arial", Font.BOLD, 20));
        back.setBackground(new Color(255, 167, 38)); // Orange
        back.setForeground(Color.WHITE);
        back.setFocusPainted(false);
        back.setCursor(new Cursor(Cursor.HAND_CURSOR));
        back.setPreferredSize(new Dimension(160, 45));

        buttonPanel.add(register);
        buttonPanel.add(back);

        form.add(buttonPanel, gbc);

        add(form, BorderLayout.CENTER);

        back.addActionListener(e -> frame.showHomeScreen());

        register.addActionListener(e -> {
            String user = username.getText().trim();
            String pass = new String(password.getPassword()).trim();
            String phoneNum = phone.getText().trim();
            String emailText = email.getText().trim();

            // Validate fields
            if (user.isEmpty() || pass.isEmpty() || phoneNum.isEmpty() || emailText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required!");
                return;
            }

            // Validate phone number: must be exactly 10 digits
            if (!phoneNum.matches("\\d{10}")) {
                JOptionPane.showMessageDialog(this, "Phone number must be exactly 10 digits.");
                return;
            }

            // Validate email format: basic pattern
            if (!Pattern.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$", emailText)) {
                JOptionPane.showMessageDialog(this, "Enter a valid email address.");
                return;
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter("users.txt", true))) {
                writer.write(user + "," + pass + "," + emailText + "," + phoneNum);
                writer.newLine();
                JOptionPane.showMessageDialog(this, "Registration Successful!");
                frame.showLoginForm();
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving user: " + ex.getMessage());
            }
        });
    }
}