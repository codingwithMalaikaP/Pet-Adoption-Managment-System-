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
//Abstraction Class
public abstract class BaseModule extends JPanel {
    
    public BaseModule() {
        setLayout(new BorderLayout(10, 10));
    }
    //Abstract Methods
    public abstract void refreshTable();
    public abstract void clearFields();
    
    protected JButton createBtn(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(120, 40));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        return btn;
    }
}
