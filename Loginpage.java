/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.petadoptionmanagementsystem;

/**
 *
 * @author arifm
 */
import javax.swing.*;
import java.awt.*;
public class Loginpage extends JFrame{
    private JTextField userField;
    private JPasswordField passField;
    private JButton loginBtn;

    public Loginpage() {
        
        setTitle("Login Pet Adoption System");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        // Main Panel 
        JPanel panel = new JPanel(new GridBagLayout());
        // Add colour Dark Blue theme
        panel.setBackground(new Color(44, 62, 80)); 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        // Header
        JLabel header = new JLabel("STAFF LOGIN", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 18));
        header.setForeground(Color.WHITE);
        gbc.gridx = 0; 
        gbc.gridy = 0; 
        gbc.gridwidth = 2;
        panel.add(header, gbc);
        // Add Username
        gbc.gridwidth = 1; 
        gbc.gridy = 1;
        JLabel userLbl = new JLabel("Username:");
        userLbl.setForeground(Color.WHITE);
        panel.add(userLbl, gbc);
        userField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(userField, gbc);
        // Password
        gbc.gridx = 0; 
        gbc.gridy = 2;
        JLabel passLbl = new JLabel("Password:");
        passLbl.setForeground(Color.WHITE);
        panel.add(passLbl, gbc);
        passField = new JPasswordField(15);
        gbc.gridx = 1;
        panel.add(passField, gbc);
        // Add Login Button
        loginBtn = new JButton("LOGIN");
        // Add Green Colour
        loginBtn.setBackground(new Color(46, 204, 113));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(loginBtn, gbc);
        add(panel);
        loginBtn.addActionListener(e -> authenticate());
    }
    // AUTHENTICATION: Entry point that validates credentials before launching Dashboard
    private void authenticate() {
        String user = userField.getText();
        String pass = new String(passField.getPassword());
        if (user.equals("admin") && pass.equals("123")) {
            // to Close the login window
            this.dispose(); 
            // Launch the main dashboard
            SwingUtilities.invokeLater(() -> new PetAdoptionManagementSystem().setVisible(true));
        }
        else {
            JOptionPane.showMessageDialog(this, "Incorrect Credentials!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Loginpage().setVisible(true));
    }
}
