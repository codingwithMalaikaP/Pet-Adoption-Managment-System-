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
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class CustomerModule extends BaseModule {
   private JTextField f1, f2, f3;
    private JTable table;
    private DefaultTableModel model;
    private final String FILE = "customers.txt";
    public CustomerModule() {
        
        // For Table Setup 
        model = new DefaultTableModel(new String[]{"Cust ID", "Name", "Phone"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table),BorderLayout.CENTER);
        
        //For Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 3, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Customer Information"));
        f1 = new JTextField();
        f2 = new JTextField();
        f3 = new JTextField();
        inputPanel.add(new JLabel(" Customer ID:")); 
        inputPanel.add(new JLabel(" Full Name:")); 
        inputPanel.add(new JLabel(" Phone Number:"));
        inputPanel.add(f1); 
        inputPanel.add(f2);
        inputPanel.add(f3);
        
        // For Buttons Panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnAdd = createBtn("Add", new Color(46, 204, 113));
        JButton btnUpdate = createBtn("Update", new Color(52, 152, 219));
        JButton btnDelete = createBtn("Delete", new Color(231, 76, 60));
        JButton btnRefresh = createBtn("View", new Color(241, 196, 15));

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnRefresh);

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(inputPanel, BorderLayout.NORTH);
        southPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(southPanel, BorderLayout.SOUTH);

        // Action Listeners
        btnAdd.addActionListener(e -> addCustomer());
        btnUpdate.addActionListener(e -> updateCustomer());
        btnDelete.addActionListener(e -> deleteCustomer());
        btnRefresh.addActionListener(e -> refreshTable());
        refreshTable(); 
    }
    private void addCustomer() {
        if(f1.getText().isEmpty()) 
         return;
        Customer c = new Customer(f1.getText(), f2.getText(), f3.getText());
        FileHandling.append(FILE, c.toString()); 
        JOptionPane.showMessageDialog(this, "Customer Added!");
        refreshTable();
        clearFields();
    }
    @Override
    public void refreshTable() {
        model.setRowCount(0);
        ArrayList<String> data = FileHandling.read(FILE);
        for (String line : data) {
            model.addRow(line.split(","));
        }
    }
    @Override
    public void clearFields() {
        f1.setText("");
        f2.setText(""); 
        f3.setText("");
    }
    // To UPDATE
    private void updateCustomer() {
        String targetId = f1.getText();
        ArrayList<String> list = new ArrayList<>();
        ArrayList<String> data = FileHandling.read(FILE);
        for (String line : data) {
            if (line.startsWith(targetId + ",")) {
                Customer c = new Customer(f1.getText(), f2.getText(), f3.getText());
                list.add(c.toString());
            } 
            else {
                list.add(line);
            }
        }
        FileHandling.save(FILE, list);
        refreshTable();
        JOptionPane.showMessageDialog(this, "Customer Updated!");
    }
    // DELETE
    private void deleteCustomer() {
        String targetId = f1.getText();
        ArrayList<String> list = new ArrayList<>();
        ArrayList<String> data = FileHandling.read(FILE);
        for (String line : data) {
            if (!line.startsWith(targetId + ",")) {
                list.add(line);
            }
        }
        FileHandling.save(FILE, list);
        refreshTable();
        JOptionPane.showMessageDialog(this, "Customer Deleted!");
        clearFields();
    }
}