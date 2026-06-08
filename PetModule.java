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
//Inheritance
public class PetModule extends BaseModule {
    private JTextField f1, f2, f3, f4;
    private JTable table;
    private DefaultTableModel model;
    private final String FILE = "pets.txt";

    public PetModule() {
 
        model = new DefaultTableModel(new String[]{"ID", "Name", "Type", "Age"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        // Input Panel
        JPanel inputs = new JPanel(new GridLayout(2, 4, 5, 5));
        f1 = new JTextField(); f2 = new JTextField(); f3 = new JTextField(); f4 = new JTextField();
        inputs.add(new JLabel("ID:")); inputs.add(f1);
        inputs.add(new JLabel("Name:")); inputs.add(f2);
        inputs.add(new JLabel("Type:")); inputs.add(f3);
        inputs.add(new JLabel("Age:")); inputs.add(f4);
        JPanel btns = new JPanel();
        JButton addBtn = createBtn("Add", new Color(46, 204, 113));
        JButton viewBtn = createBtn("View", new Color(241, 196, 15));
        JButton delBtn = createBtn("Delete", new Color(231, 76, 60));
        btns.add(addBtn); btns.add(viewBtn); btns.add(delBtn);
        
        JPanel south = new JPanel(new BorderLayout());
        south.add(inputs, BorderLayout.NORTH);
        south.add(btns, BorderLayout.SOUTH);
        add(south, BorderLayout.SOUTH);
        // Actions
        addBtn.addActionListener(e -> {
            //Using the Pet Object
            Pet p = new Pet(f1.getText(), f2.getText(), f3.getText(), f4.getText());
            FileHandling.append(FILE, p.toString());
            refreshTable();
            clearFields(); 
        });
        viewBtn.addActionListener(e -> refreshTable());
        delBtn.addActionListener(e -> {
            deleteRecord(f1.getText());
            refreshTable();
            clearFields();
        });
        refreshTable();
    }
    @Override
    //Polymorphism: Custom implementation of the refresh rule
    public void refreshTable() {
        model.setRowCount(0);
        ArrayList<String> data = FileHandling.read(FILE); 
        for (String line : data) {
            model.addRow(line.split(","));
        }
    }
    @Override
    public void clearFields() {
        
        f1.setText(""); f2.setText(""); f3.setText(""); f4.setText("");  
     }
    private void deleteRecord(String id) {
        ArrayList<String> lines = FileHandling.read(FILE);
        ArrayList<String> newList = new ArrayList<>();
        for (String s : lines) {
            if (!s.startsWith(id + ",")) {
                newList.add(s);
            }
        }
        FileHandling.save(FILE, newList);
    }
}