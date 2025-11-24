import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;

public class IDCardGeneratorSystemgenerator extends JFrame {
    private JTextField nameField, rollField, courseField, validField;
    private JTextField addressField, bloodGroupField, emergencyContactField;
    private JComboBox<String> branchCombo, schoolCombo;
    private ButtonGroup genderGroup;
    private JRadioButton maleButton, femaleButton;
    private JLabel photoLabel;
    private BufferedImage cardFrontImage, cardBackImage;
    private boolean showingFront = true;
    private ImageIcon photoIcon;
    private ImageIcon logoIcon;

    public IDCardGeneratorSystemgenerator() {
        setTitle("Student ID Card Generator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(new Color(240, 240, 250));

        JPanel inputPanel = createInputPanel();
        JPanel previewPanel = createPreviewPanel();

        mainPanel.add(inputPanel, BorderLayout.WEST);
        mainPanel.add(previewPanel, BorderLayout.CENTER);

        add(mainPanel);
        setSize(1100, 750);
        setLocationRelativeTo(null);
        setResizable(false);

        logoIcon = new ImageIcon("C:/PROJECT ID CARD/webapp/college logo.png"); // Make sure path is correct
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel("Student Details");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        nameField = createTextField();
        rollField = createTextField();

        String[] branches = {"Select Branch", "CSE", "AIML", "BCA", "MCA"};
        branchCombo = new JComboBox<>(branches);

        String[] schools = {"Select School", "School of Engineering", "School of Law", "School of Architecture", "School of Informatics", "School of Management"};
        schoolCombo = new JComboBox<>(schools);

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.setBackground(Color.WHITE);
        maleButton = new JRadioButton("Male");
        femaleButton = new JRadioButton("Female");
        genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);
        genderPanel.add(maleButton);
        genderPanel.add(femaleButton);

        courseField = createTextField();
        validField = createTextField();
        addressField = createTextField();
        bloodGroupField = createTextField();
        emergencyContactField = createTextField();

        photoLabel = new JLabel();
        photoLabel.setPreferredSize(new Dimension(150, 180));
        photoLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        photoLabel.setHorizontalAlignment(JLabel.CENTER);

        JButton uploadButton = new JButton("Upload Photo");
        uploadButton.addActionListener(e -> uploadPhoto());

        JButton generateButton = new JButton("Generate ID Card");
        generateButton.addActionListener(e -> generateCard());

        JButton resetButton = new JButton("Reset");
        resetButton.addActionListener(e -> resetForm());

        JButton flipButton = new JButton("Flip Card");
        flipButton.addActionListener(e -> flipCard());

        panel.add(titleLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));

        panel.add(createFormField("Full Name:", nameField));
        panel.add(createFormField("Roll Number:", rollField));
        panel.add(createFormField("School:", schoolCombo));
        panel.add(createFormField("Branch:", branchCombo));
        panel.add(createFormField("Gender:", genderPanel));
        panel.add(createFormField("Course:", courseField));
        panel.add(createFormField("Valid Until:", validField));
        panel.add(createFormField("Address:", addressField));
        panel.add(createFormField("Blood Group:", bloodGroupField));
        panel.add(createFormField("Emergency No:", emergencyContactField));

        panel.add(createFormField("Photo:", photoLabel));
        panel.add(uploadButton);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));

        panel.add(generateButton);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(flipButton);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(resetButton);

        return panel;
    }

    private JPanel createPreviewPanel() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (showingFront && cardFrontImage != null) {
                    g.drawImage(cardFrontImage, 0, 0, null);
                } else if (!showingFront && cardBackImage != null) {
                    g.drawImage(cardBackImage, 0, 0, null);
                }
            }
        };
        panel.setPreferredSize(new Dimension(400, 600));
        panel.setBorder(BorderFactory.createTitledBorder("ID Card Preview"));
        return panel;
    }

    private JTextField createTextField() {
        JTextField field = new JTextField(20);
        field.setMaximumSize(new Dimension(300, 30));
        return field;
    }

    private JPanel createFormField(String label, Component component) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblField = new JLabel(label);
        lblField.setPreferredSize(new Dimension(130, 25));

        panel.add(lblField);
        panel.add(Box.createRigidArea(new Dimension(10, 0)));
        panel.add(component);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));

        return panel;
    }

    private void uploadPhoto() {
        JFileChooser fileChooser = new JFileChooser();
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                ImageIcon icon = new ImageIcon(fileChooser.getSelectedFile().getPath());
                Image img = icon.getImage().getScaledInstance(150, 180, Image.SCALE_SMOOTH);
                photoIcon = new ImageIcon(img);
                photoLabel.setIcon(photoIcon);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error loading image!");
            }
        }
    }

    private void generateCard() {
        if (!validateForm()) {
            return;
        }

        cardFrontImage = new BufferedImage(400, 600, BufferedImage.TYPE_INT_RGB);
        cardBackImage = new BufferedImage(400, 600, BufferedImage.TYPE_INT_RGB);

        drawFront(cardFrontImage.createGraphics());
        drawBack(cardBackImage.createGraphics());

        repaint();
        JOptionPane.showMessageDialog(this, "ID Card Generated Successfully!");
    }

    private void drawFront(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, 400, 600);

        g2d.setColor(new Color(70, 130, 180));
        g2d.fillRect(0, 0, 400, 80);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 22));
        g2d.drawString("AURORA UNIVERSITY", 20, 45);

        if (logoIcon != null) {
            Image logoImg = logoIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
            g2d.drawImage(logoImg, 310, 10, null); // right side logo
        }

        if (photoIcon != null) {
            g2d.drawImage(photoIcon.getImage(), 125, 100, 150, 180, null);
        }

        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.PLAIN, 16));
        int y = 320;
        int spacing = 30;
        g2d.drawString("Name: " + nameField.getText(), 30, y);
        g2d.drawString("Roll No: " + rollField.getText(), 30, y + spacing);
        g2d.drawString("School: " + schoolCombo.getSelectedItem(), 30, y + 2 * spacing);
        g2d.drawString("Branch: " + branchCombo.getSelectedItem(), 30, y + 3 * spacing);
        g2d.drawString("Gender: " + (maleButton.isSelected() ? "Male" : "Female"), 30, y + 4 * spacing);
        g2d.drawString("Course: " + courseField.getText(), 30, y + 5 * spacing);
        g2d.drawString("Valid Until: " + validField.getText(), 30, y + 6 * spacing);

        g2d.setColor(new Color(70, 130, 180));
        g2d.fillRect(0, 550, 400, 50);

        g2d.dispose();
    }

    private void drawBack(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, 400, 600);

        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        int y = 100;
        int spacing = 40;
        g2d.drawString("Address: " + addressField.getText(), 30, y);
        g2d.drawString("Blood Group: " + bloodGroupField.getText(), 30, y + spacing);
        g2d.drawString("Emergency No: " + emergencyContactField.getText(), 30, y + 2 * spacing);

        g2d.setColor(new Color(70, 130, 180));
        g2d.fillRect(0, 500, 400, 100);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Times New Roman", Font.BOLD, 12));

        String[] footer = {
            "AURORA HIGHER EDUCATION AND RESEARCH ACADEMY",
            "(Deemed to be University)",
            "Uppal, Hyderabad - 500098, Telangana",
            "+91 9100123456",
            "www.aurora.edu.in"
        };

        FontMetrics fm = g2d.getFontMetrics();
        int footerY = 520;
        int lineSpacing = 15;

        for (String line : footer) {
            int textWidth = fm.stringWidth(line);
            g2d.drawString(line, (400 - textWidth) / 2, footerY);
            footerY += lineSpacing;
        }

        g2d.dispose();
    }

    private boolean validateForm() {
        if (nameField.getText().trim().isEmpty() ||
            rollField.getText().trim().isEmpty() ||
            schoolCombo.getSelectedIndex() == 0 ||
            branchCombo.getSelectedIndex() == 0 ||
            (!maleButton.isSelected() && !femaleButton.isSelected()) ||
            courseField.getText().trim().isEmpty() ||
            validField.getText().trim().isEmpty() ||
            addressField.getText().trim().isEmpty() ||
            bloodGroupField.getText().trim().isEmpty() ||
            emergencyContactField.getText().trim().isEmpty() ||
            photoIcon == null) {

            JOptionPane.showMessageDialog(this,
                "Please fill all fields and upload a photo!",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private void resetForm() {
        nameField.setText("");
        rollField.setText("");
        schoolCombo.setSelectedIndex(0);
        branchCombo.setSelectedIndex(0);
        genderGroup.clearSelection();
        courseField.setText("");
        validField.setText("");
        addressField.setText("");
        bloodGroupField.setText("");
        emergencyContactField.setText("");
        photoLabel.setIcon(null);
        cardFrontImage = null;
        cardBackImage = null;
        showingFront = true;
        repaint();
    }

    private void flipCard() {
        showingFront = !showingFront;
        repaint();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            new IDCardGeneratorSystemgenerator().setVisible(true);
        });
    }
}



















