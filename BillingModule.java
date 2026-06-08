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

public class BillingModule extends JPanel {

    private JTextField f1, f2, f3, f4;
    private JTable table;
    private DefaultTableModel model;
    private final String FILE = "bills.txt";

    public BillingModule() {

        setLayout(new BorderLayout(10, 10));

        // Table Setup
        model = new DefaultTableModel(
                new String[]{"Bill ID", "Pet ID", "Cust ID", "Amount"}, 0);

        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // Input Panel
        JPanel p = new JPanel(new GridLayout(2, 4, 10, 10));

        p.setBorder(BorderFactory.createTitledBorder("Billing CRUD Operations"));

        f1 = new JTextField();
        f2 = new JTextField();
        f3 = new JTextField();
        f4 = new JTextField();

        p.add(new JLabel("Enter Bill ID:"));
        p.add(f1);

        p.add(new JLabel("Pet ID:"));
        p.add(f2);

        p.add(new JLabel("Cust ID:"));
        p.add(f3);

        p.add(new JLabel("Amount:"));
        p.add(f4);

        // Buttons
        JPanel btns = new JPanel(new FlowLayout());

        JButton btnAdd = createBtn("Generate Bill", new Color(46, 204, 113));
        JButton btnView = createBtn("View History", new Color(241, 196, 15));
        JButton btnDelete = createBtn("Delete Bill", new Color(231, 76, 60));

        btns.add(btnAdd);
        btns.add(btnView);
        btns.add(btnDelete);

        JPanel south = new JPanel(new BorderLayout());

        south.add(p, BorderLayout.NORTH);
        south.add(btns, BorderLayout.SOUTH);

        add(south, BorderLayout.SOUTH);

        // Action Listeners
        btnAdd.addActionListener(e -> generateBill());

        btnView.addActionListener(e -> refreshTable());

        btnDelete.addActionListener(e -> deleteBill());

        refreshTable();
    }

    // DELETE BILL
    private void deleteBill() {

        String idToDelete = f1.getText().trim();

        if (idToDelete.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please enter Bill ID to delete.");

            return;
        }

        ArrayList<String> updatedRecords = new ArrayList<>();

        boolean found = false;

        try (BufferedReader br =
                     new BufferedReader(new FileReader(FILE))) {

            String line;

            while ((line = br.readLine()) != null) {

                if (!line.startsWith(idToDelete + ",")) {

                    updatedRecords.add(line);

                } else {

                    found = true;
                }
            }

        } catch (IOException e) {

            JOptionPane.showMessageDialog(this,
                    "File not found.");
        }

        if (found) {

            try (PrintWriter pw =
                         new PrintWriter(new FileWriter(FILE))) {

                for (String record : updatedRecords) {

                    pw.println(record);
                }

                JOptionPane.showMessageDialog(this,
                        "Bill Deleted Successfully!");

            } catch (IOException e) {

                JOptionPane.showMessageDialog(this,
                        "Error writing file.");
            }

        } else {

            JOptionPane.showMessageDialog(this,
                    "Bill ID not found.");
        }

        refreshTable();

        clearFields();
    }

    private void generateBill() {

        String billId = f1.getText().trim();
        String petId = f2.getText().trim();
        String custId = f3.getText().trim();
        String amount = f4.getText().trim();

        if (billId.isEmpty() || petId.isEmpty()
                || custId.isEmpty() || amount.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill all fields!");

            return;
        }

        boolean customerFound = false;

        ArrayList<String> customers =
                FileHandling.read("customers.txt");

        for (String line : customers) {

            if (line.startsWith(custId + ",")) {

                customerFound = true;
                break;
            }
        }

        if (!customerFound) {

            JOptionPane.showMessageDialog(this,
                    "Customer ID does not exist!");

            return;
        }

        boolean petFound = false;

        ArrayList<String> pets =
                FileHandling.read("pets.txt");

        for (String line : pets) {

            if (line.startsWith(petId + ",")) {

                petFound = true;
                break;
            }
        }

        if (!petFound) {

            JOptionPane.showMessageDialog(this,
                    "Pet ID does not exist!");

            return;
        }

        // Save Bill
        String data = billId + "," + petId + ","
                + custId + "," + amount;

        FileHandling.append(FILE, data);

        JOptionPane.showMessageDialog(this,
                "Bill Generated Successfully!");

        refreshTable();

        clearFields();
    }

    // REFRESH TABLE
    private void refreshTable() {

        model.setRowCount(0);

        try (BufferedReader br =
                     new BufferedReader(new FileReader(FILE))) {

            String line;

            while ((line = br.readLine()) != null) {

                model.addRow(line.split(","));
            }

        } catch (IOException e) {

        }
    }

    private JButton createBtn(String t, Color c) {

        JButton b = new JButton(t);

        b.setBackground(c);
        b.setForeground(Color.WHITE);

        b.setPreferredSize(new Dimension(140, 40));

        b.setFocusPainted(false);

        b.setFont(new Font("Arial", Font.BOLD, 12));

        return b;
    }

    private void clearFields() {

        f1.setText("");
        f2.setText("");
        f3.setText("");
        f4.setText("");
    }
}