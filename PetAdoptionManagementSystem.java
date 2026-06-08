/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.petadoptionmanagementsystem;

/**
 *
 * @author arifm
 */
import javax.swing.*;
import java.awt.*;

public class PetAdoptionManagementSystem extends JFrame {
    
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);
    
    public PetAdoptionManagementSystem() {
        setTitle("Pet Adoption System - Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        // Sidebar
        JPanel sidebar = new JPanel(new GridLayout(5, 1, 10, 10));
        sidebar.setBackground(new Color(44, 62, 80));
        
        JButton b1 = createSideBtn("Pets");
        JButton b2 = createSideBtn("Customers");
        JButton b3 = createSideBtn("Billing");
        JButton b4 = createSideBtn("Exit");
        sidebar.add(b1); sidebar.add(b2); sidebar.add(b3); sidebar.add(b4);
        // Adding Modules to CardLayout
        mainPanel.add(new PetModule(), "Pets");
        mainPanel.add(new CustomerModule(), "Cust");
        mainPanel.add(new BillingModule(), "Bill");

        b1.addActionListener(e -> cardLayout.show(mainPanel, "Pets"));
        b2.addActionListener(e -> cardLayout.show(mainPanel, "Cust"));
        b3.addActionListener(e -> cardLayout.show(mainPanel, "Bill"));
        b4.addActionListener(e -> System.exit(0));
        add(sidebar, BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);
    }
    private JButton createSideBtn(String t) {
        JButton b = new JButton(t);
        b.setForeground(Color.WHITE);
        b.setBackground(new Color(52, 73, 94));
        b.setOpaque(true); 
        b.setContentAreaFilled(true); 
        b.setBorderPainted(true);
        b.setFocusPainted(false);
        b.setFont(new Font("Arial", Font.BOLD, 14));
        return b;
    }
    public static void main(String[] args) {
        try {
        UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
    } 
    catch (Exception e) {
        e.printStackTrace();
    }
    SwingUtilities.invokeLater(() -> new Loginpage().setVisible(true));
}
}
