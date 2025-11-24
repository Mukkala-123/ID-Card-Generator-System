package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;

public class IDCardGeneratorPanel extends JPanel {
    private JTextField nameField, rollField, courseField, validField, addressField, bloodGroupField, emergencyContactField;
    private JComboBox<String> schoolCombo, branchCombo;
    private JRadioButton maleButton, femaleButton;
    private ButtonGroup genderGroup;
    private JLabel photoLabel;
    private ImageIcon uploadedPhoto;

    private boolean showingFront = true;
    private final int CARD_WIDTH = 420;
    private final int CARD_HEIGHT = 290;

    private final Color AURORA_BLUE = new Color(0, 51, 102);
    private final Color LIGHT_GRAY = new Color(240, 240, 240);
    private final Color RED = new Color(255, 0, 0);
    private final Color FOOTER_COLOR = new Color(0, 0, 0);
    private final int BORDER_THICKNESS = 2;

    public IDCardGeneratorPanel(String username) {
        setLayout(new BorderLayout());
        setBackground(new Color(232, 240, 254)); // Light blue background

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(420);
        splitPane.setResizeWeight(0.3);

        JPanel formPanel = createFormPanel();
        JScrollPane scrollPane = new JScrollPane(formPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setBorder(null);

        JPanel previewPanel = createPreviewPanel();

        splitPane.setLeftComponent(scrollPane);
        splitPane.setRightComponent(previewPanel);

        add(splitPane, BorderLayout.CENTER);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 230));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            }
        };
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        // Heading
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        JLabel heading = new JLabel("Enter Student Details");
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(new Color(21, 101, 192));
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(heading, gbc);

        gbc.gridwidth = 1;

        // Full Name
        row++;
        addLabel(panel, "Full Name:", gbc, 0, row);
        nameField = addTextField(panel, gbc, 1, row);

        // Roll Number
        row++;
        addLabel(panel, "Roll Number:", gbc, 0, row);
        rollField = addTextField(panel, gbc, 1, row);

        // Course
        row++;
        addLabel(panel, "Course:", gbc, 0, row);
        courseField = addTextField(panel, gbc, 1, row);

        // Valid Until
        row++;
        addLabel(panel, "Valid Until:", gbc, 0, row);
        validField = addTextField(panel, gbc, 1, row);

        // Address
        row++;
        addLabel(panel, "Address:", gbc, 0, row);
        addressField = addTextField(panel, gbc, 1, row);

        // Blood Group
        row++;
        addLabel(panel, "Blood Group:", gbc, 0, row);
        bloodGroupField = addTextField(panel, gbc, 1, row);

        // Emergency Contact
        row++;
        addLabel(panel, "Emergency Contact:", gbc, 0, row);
        emergencyContactField = addTextField(panel, gbc, 1, row);

        // School
        row++;
        addLabel(panel, "School:", gbc, 0, row);
        gbc.gridx = 1;
        gbc.gridy = row;
        schoolCombo = new JComboBox<>(new String[]{"School of Engineering", "School of Management", "School of Arts", "Other"});
        schoolCombo.setFont(new Font("Arial", Font.PLAIN, 16));
        panel.add(schoolCombo, gbc);

        // Branch
        row++;
        addLabel(panel, "Branch:", gbc, 0, row);
        gbc.gridx = 1;
        gbc.gridy = row;
        branchCombo = new JComboBox<>(new String[]{"CSE", "ECE", "EEE", "Mechanical", "Civil", "MBA", "BBA", "Other"});
        branchCombo.setFont(new Font("Arial", Font.PLAIN, 16));
        panel.add(branchCombo, gbc);

        // Gender
        row++;
        addLabel(panel, "Gender:", gbc, 0, row);
        gbc.gridx = 1;
        gbc.gridy = row;
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        genderPanel.setOpaque(false);
        maleButton = new JRadioButton("Male");
        femaleButton = new JRadioButton("Female");
        maleButton.setFont(new Font("Arial", Font.PLAIN, 16));
        femaleButton.setFont(new Font("Arial", Font.PLAIN, 16));
        genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);
        genderPanel.add(maleButton);
        genderPanel.add(femaleButton);
        panel.add(genderPanel, gbc);

        // Photo
        row++;
        addLabel(panel, "Photo:", gbc, 0, row);
        gbc.gridx = 1;
        gbc.gridy = row;
        photoLabel = new JLabel();
        photoLabel.setPreferredSize(new Dimension(120, 120));
        photoLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        panel.add(photoLabel, gbc);

        // Upload Button
        row++;
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        JButton uploadBtn = new JButton("Upload Photo");
        styleButton(uploadBtn, new Color(25, 118, 210));
        uploadBtn.addActionListener(this::uploadPhoto);
        panel.add(uploadBtn, gbc);

        // Action Buttons
        row++;
        gbc.gridy = row;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setOpaque(false);

        JButton generateBtn = new JButton("Generate ID Card");
        styleButton(generateBtn, new Color(56, 142, 60)); // Green
        generateBtn.addActionListener(e -> {
            String errorMessage = validateFields();
            if (errorMessage == null) {
                repaint();
            } else {
                JOptionPane.showMessageDialog(this, errorMessage, "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton flipBtn = new JButton("Flip Card");
        styleButton(flipBtn, new Color(142, 36, 170)); // Purple
        flipBtn.addActionListener(e -> {
            showingFront = !showingFront;
            repaint();
        });

        JButton resetBtn = new JButton("Reset");
        styleButton(resetBtn, new Color(211, 47, 47)); // Red
        resetBtn.addActionListener(e -> resetForm());

        JButton downloadBtn = new JButton("Download ID Card");
        styleButton(downloadBtn, new Color(255, 167, 38)); // Orange
        downloadBtn.addActionListener(this::downloadIDCard);

        buttonPanel.add(generateBtn);
        buttonPanel.add(flipBtn);
        buttonPanel.add(resetBtn);
        buttonPanel.add(downloadBtn);

        panel.add(buttonPanel, gbc);

        return panel;
    }

    private void addLabel(JPanel panel, String text, GridBagConstraints gbc, int x, int y) {
        gbc.gridx = x;
        gbc.gridy = y;
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(label, gbc);
    }

    private JTextField addTextField(JPanel panel, GridBagConstraints gbc, int x, int y) {
        gbc.gridx = x;
        gbc.gridy = y;
        JTextField field = new JTextField();
        field.setFont(new Font("Arial", Font.PLAIN, 16));
        field.setPreferredSize(new Dimension(180, 28));
        panel.add(field, gbc);
        return field;
    }

    private void styleButton(JButton button, Color bgColor) {
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(160, 38));
    }

    private JPanel createPreviewPanel() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Background color for the entire panel
                g2d.setColor(new Color(232, 240, 254));
                g2d.fillRect(0, 0, getWidth(), getHeight());

                // Card background with rounded corners
                g2d.setColor(Color.WHITE);
                int x = (getWidth() - CARD_WIDTH) / 2;
                int y = (getHeight() - CARD_HEIGHT) / 2;
                RoundRectangle2D.Float roundedRect = new RoundRectangle2D.Float(x, y, CARD_WIDTH, CARD_HEIGHT, 15, 15);
                g2d.fill(roundedRect);

                // Draw border
                g2d.setColor(Color.BLACK);
                g2d.setStroke(new BasicStroke(BORDER_THICKNESS));
                g2d.draw(roundedRect);

                g2d.setColor(Color.BLACK);

                if (showingFront) {
                    drawFront(g2d, x, y);
                } else {
                    drawBack(g2d, x, y);
                }
            }
        };
        return panel;
    }

    private void drawFront(Graphics2D g2d, int x, int y) {
        // Draw Aurora Deemed to be University
        g2d.setColor(AURORA_BLUE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        String mainText = "AURORA ";
        String subText = "DEEMED TO BE ";
        String universityText = "UNIVERSITY";
        Font subFont = new Font("Arial", Font.PLAIN, 12);

        int mainTextWidth = g2d.getFontMetrics().stringWidth(mainText);
        int subTextWidth = g2d.getFontMetrics(subFont).stringWidth(subText);

        g2d.drawString(mainText, x + 20, y + 40);
        g2d.setFont(subFont);
        g2d.setColor(RED);
        g2d.drawString(subText, x + 20 + mainTextWidth, y + 40);
        g2d.setColor(AURORA_BLUE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString(universityText, x + 20 + mainTextWidth + subTextWidth, y + 40);

        // Draw logo
        ImageIcon logo = new ImageIcon("C:\\PROJECT ID CARD\\assets\\leftLogo.png");
        Image scaledLogo = logo.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledLogo);
        g2d.drawImage(scaledIcon.getImage(), x + CARD_WIDTH - 100, y + 15, scaledIcon.getIconWidth(), scaledIcon.getIconHeight(), null);

        // Draw School of Engineering
        g2d.setFont(new Font("Arial", Font.BOLD, 16));
        FontMetrics fm = g2d.getFontMetrics();
        int schoolNameWidth = fm.stringWidth("SCHOOL OF ENGINEERING");
        int schoolNameX = x + (CARD_WIDTH - schoolNameWidth) / 2;
        g2d.drawString("SCHOOL OF ENGINEERING", schoolNameX, y + 65);

        // Draw Photo
        if (uploadedPhoto != null) {
            g2d.drawImage(uploadedPhoto.getImage(), x + 20, y + 110, 100, 100, null);
        } else {
            g2d.setColor(Color.GRAY);
            g2d.fillRect(x + 20, y + 110, 100, 100);
            g2d.setColor(Color.BLACK);
            g2d.drawRect(x + 20, y + 110, 100, 100);
        }

        // Draw Text
        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        int startY = y + 110;
        int spacing = 26;
        int labelX = x + 130;
        int dataX = x + 200;

        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("Name: ", labelX, startY + 15);
        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        g2d.drawString(nameField.getText(), dataX, startY + 15);

        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("Roll No: ", labelX, startY + spacing + 15);
        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        g2d.drawString(rollField.getText(), dataX, startY + spacing + 15);

        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("School: ", labelX, startY + 2 * spacing + 15);
        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        g2d.drawString(schoolCombo.getSelectedItem().toString(), dataX, startY + 2 * spacing + 15);

        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("Branch: ", labelX, startY + 3 * spacing + 15);
        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        g2d.drawString(branchCombo.getSelectedItem().toString(), dataX, startY + 3 * spacing + 15);

        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("Gender: ", labelX, startY + 4 * spacing + 15);
        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        g2d.drawString((maleButton.isSelected() ? "Male" : femaleButton.isSelected() ? "Female" : ""), dataX, startY + 4 * spacing + 15);

        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("Course: ", labelX, startY + 5 * spacing + 15);
        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        g2d.drawString(courseField.getText(), dataX, startY + 5 * spacing + 15);

        g2d.setFont(new Font("Arial", Font.BOLD, 14));
        g2d.drawString("Valid Until: ", labelX, startY + 6 * spacing + 15);
        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        g2d.drawString(validField.getText(), dataX, startY + 6 * spacing + 15);
    }

    private void drawBack(Graphics2D g2d, int x, int y) {
        g2d.setFont(new Font("Arial", Font.BOLD, 16));
        g2d.setColor(Color.BLACK);

        // Address Wrapping
        String address = "Address: " + addressField.getText();
        Font font = new Font("Arial", Font.PLAIN, 14);
        g2d.setFont(font);
        FontMetrics fm = g2d.getFontMetrics(font);
        int addressWidth = CARD_WIDTH - 40;
        int addressY = y + 50;
        if (fm.stringWidth(address) > addressWidth) {
            String[] words = address.split(" ");
            String line = "";
            for (String word : words) {
                if (fm.stringWidth(line + word) < addressWidth) {
                    line += word + " ";
                } else {
                    g2d.drawString(line, x + 20, addressY);
                    line = word + " ";
                    addressY += 20;
                }
            }
            g2d.drawString(line, x + 20, addressY);
            y = addressY + 30;
        } else {
            g2d.drawString(address, x + 20, addressY);
            y += 30;
        }

        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        g2d.drawString("Blood Group: " + bloodGroupField.getText(), x + 20, y + 50);
        g2d.drawString("Emergency Contact: " + emergencyContactField.getText(), x + 20, y + 80);

        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(BORDER_THICKNESS));
        int lineY = y + 130;
        g2d.drawLine(x + 20, lineY, x + CARD_WIDTH - 20, lineY);

        g2d.setFont(new Font("TimesNewRoman", Font.PLAIN, 12));
        String[] footer = {
                "AURORA HIGHER EDUCATION AND RESEARCH ACADEMY",
                "(Deemed to be University)",
                "Uppal, Hyderabad - 500098, Telangana",
                "+91 9100123456",
                "www.aurora.edu.in"
        };

        int footerStartY = y + CARD_HEIGHT - 10;
        int lineHeight = 18;
        int totalFooterHeight = footer.length * lineHeight;
        int footerY = footerStartY - totalFooterHeight - 15;

        int footerWidth = 0;
        for (String line : footer) {
            int stringWidth = g2d.getFontMetrics().stringWidth(line);
            footerWidth = Math.max(footerWidth, stringWidth);
        }
        int footerX = x + (CARD_WIDTH - footerWidth) / 2;

        g2d.setColor(FOOTER_COLOR);
        for (String line : footer) {
            int lineX = x + (CARD_WIDTH - g2d.getFontMetrics().stringWidth(line)) / 2;
            if (line.contains("Deemed")) {
                g2d.setColor(RED);
                g2d.setFont(new Font("Arial", Font.PLAIN, 10));
                g2d.drawString(line, lineX, footerY);
                g2d.setColor(FOOTER_COLOR);
                g2d.setFont(new Font("Arial", Font.PLAIN, 12));
            } else {
                g2d.drawString(line, lineX, footerY);
            }
            footerY += lineHeight;
        }
    }

    private void uploadPhoto(ActionEvent e) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            uploadedPhoto = new ImageIcon(new ImageIcon(file.getAbsolutePath()).getImage().getScaledInstance(110, 110, Image.SCALE_SMOOTH));
            photoLabel.setIcon(uploadedPhoto);
        }
    }

    private void resetForm() {
        nameField.setText("");
        rollField.setText("");
        courseField.setText("");
        validField.setText("");
        addressField.setText("");
        bloodGroupField.setText("");
        emergencyContactField.setText("");
        schoolCombo.setSelectedIndex(0);
        branchCombo.setSelectedIndex(0);
        genderGroup.clearSelection();
        photoLabel.setIcon(null);
        uploadedPhoto = null;
        showingFront = true;
        repaint();
    }

    private String validateFields() {
        if (nameField.getText().isEmpty()) {
            return "Please enter your Name.";
        }
        if (rollField.getText().isEmpty()) {
            return "Please enter your Roll Number.";
        }
        if (courseField.getText().isEmpty()) {
            return "Please enter your Course.";
        }
        if (validField.getText().isEmpty()) {
            return "Please enter the Validity Date.";
        }
        if (addressField.getText().isEmpty()) {
            return "Please enter your Address.";
        }
        if (bloodGroupField.getText().isEmpty()) {
            return "Please enter your Blood Group.";
        }
        if (!isValidPhoneNumber(emergencyContactField.getText())) {
            return "Please enter a valid 10-digit Emergency Contact Number.";
        }
        if (schoolCombo.getSelectedIndex() == -1) {
            return "Please select your School.";
        }
        if (branchCombo.getSelectedIndex() == -1) {
            return "Please select your Branch.";
        }
        if (genderGroup.getSelection() == null) {
            return "Please select your Gender.";
        }
        if (uploadedPhoto == null) {
            return "Please upload your Photo.";
        }
        return null;
    }

    private boolean isValidPhoneNumber(String phoneNumber) {
        return phoneNumber.matches("\\d{10}");
    }

    private void downloadIDCard(ActionEvent e) {
        Component c = (Component) e.getSource();
        Window win = SwingUtilities.getWindowAncestor(c);

        JPanel panel = createPreviewPanel();
        panel.setSize(CARD_WIDTH, CARD_HEIGHT);
        BufferedImage image = new BufferedImage(CARD_WIDTH, CARD_HEIGHT, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = image.createGraphics();
        panel.paint(g2d);
        g2d.dispose();

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save ID Card");
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("PNG Image", "png"));

        if (fileChooser.showSaveDialog(win) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            if (!file.getName().toLowerCase().endsWith(".png")) {
                file = new File(file.getParentFile(), file.getName() + ".png");
            }
            try {
                ImageIO.write(image, "png", file);
                JOptionPane.showMessageDialog(this, "ID Card saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving ID Card: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}