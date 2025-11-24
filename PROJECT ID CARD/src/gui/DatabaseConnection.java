package gui;

import java.sql.*;
import javax.swing.*;
import org.mindrot.jbcrypt.BCrypt;

public class DatabaseConnection {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/idcarddb";
    private static final String DB_USER = "root"; // change if needed
    private static final String DB_PASSWORD = "Swetha@2005"; // change if needed

    // Get database connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    // Register user
    public static void registerUser(String username, String password) {
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

        try (Connection conn = getConnection()) {
            PreparedStatement checkStmt = conn.prepareStatement("SELECT * FROM users WHERE username = ?");
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(null, "Username already exists. Please choose a different one.", "Registration Error", JOptionPane.ERROR_MESSAGE);
            } else {
                PreparedStatement insertStmt = conn.prepareStatement("INSERT INTO users (username, password) VALUES (?, ?)");
                insertStmt.setString(1, username);
                insertStmt.setString(2, hashedPassword);
                insertStmt.executeUpdate();
                JOptionPane.showMessageDialog(null, "Registration successful!");
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Registration Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Login user
    public static boolean loginUser(String username, String password) {
        try (Connection conn = getConnection()) {
            PreparedStatement stmt = conn.prepareStatement("SELECT password FROM users WHERE username = ?");
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String storedHashedPassword = rs.getString("password");
                if (BCrypt.checkpw(password, storedHashedPassword)) {
                    JOptionPane.showMessageDialog(null, "Login successful!");
                    return true;
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid password.", "Login Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(null, "Username not found.", "Login Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage(), "Login Error", JOptionPane.ERROR_MESSAGE);
        }
        return false;
    }

    // Save ID card data (UPDATED)
    public static void saveIDCardData(String username, String name, String rollNumber, String course, String validUntil,
                                      String gender, String school, String branch,
                                      String address, String bloodGroup, String phone, String emergencyContact,
                                      byte[] photoBytes) {

        String query = "INSERT INTO id_cards (username, name, roll_number, course, valid_until, gender, school, branch, address, blood_group, phone, emergency_contact, photo) " +
                       "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, username);
            stmt.setString(2, name);
            stmt.setString(3, rollNumber);
            stmt.setString(4, course);
            stmt.setString(5, validUntil);
            stmt.setString(6, gender);
            stmt.setString(7, school);
            stmt.setString(8, branch);
            stmt.setString(9, address);
            stmt.setString(10, bloodGroup);
            stmt.setString(11, phone);
            stmt.setString(12, emergencyContact);
            stmt.setBytes(13, photoBytes);

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "ID Card data saved successfully!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error saving data: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error handling image: " + ex.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Main method to test connection
    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            JOptionPane.showMessageDialog(null, "Database connection successful!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Connection failed: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
