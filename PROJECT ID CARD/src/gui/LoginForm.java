package gui;

import javax.swing.*;
import java.awt.*;
import java.io.*;

public class LoginForm extends JPanel {
    public LoginForm(MainFrame frame) {
        setLayout(new BorderLayout());
        setBackground(new Color(232, 240, 254)); // Light blue background

        JLabel title = new JLabel("Login", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setForeground(new Color(21, 101, 192));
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
        form.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.BOLD, 22));
        form.add(userLabel, gbc);

        gbc.gridx = 1;
        JTextField username = new JTextField(15);
        username.setFont(new Font("Arial", Font.PLAIN, 20));
        form.add(username, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.BOLD, 22));
        form.add(passLabel, gbc);

        gbc.gridx = 1;
        JPasswordField password = new JPasswordField(15);
        password.setFont(new Font("Arial", Font.PLAIN, 20));
        form.add(password, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        buttonPanel.setOpaque(false);

        JButton login = new JButton("Login");
        login.setFont(new Font("Arial", Font.BOLD, 20));
        login.setBackground(new Color(25, 118, 210));
        login.setForeground(Color.WHITE);
        login.setFocusPainted(false);
        login.setCursor(new Cursor(Cursor.HAND_CURSOR));
        login.setPreferredSize(new Dimension(160, 45));

        JButton back = new JButton("Back to Home");
        back.setFont(new Font("Arial", Font.BOLD, 20));
        back.setBackground(new Color(255, 167, 38));
        back.setForeground(Color.WHITE);
        back.setFocusPainted(false);
        back.setCursor(new Cursor(Cursor.HAND_CURSOR));
        back.setPreferredSize(new Dimension(200, 45));

        buttonPanel.add(login);
        buttonPanel.add(back);

        form.add(buttonPanel, gbc);

        add(form, BorderLayout.CENTER);

        back.addActionListener(e -> frame.showHomeScreen());

        login.addActionListener(e -> {
            String user = username.getText();
            String pass = new String(password.getPassword());

            if (isValidLogin(user, pass)) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                frame.showIDCardGenerator();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password!");
            }
        });
    }

    private boolean isValidLogin(String username, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2 && parts[0].equals(username) && parts[1].equals(password)) {
                    return true;
                }
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return false;
    }
}