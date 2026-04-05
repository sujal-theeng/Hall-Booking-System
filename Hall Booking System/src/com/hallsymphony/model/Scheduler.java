package com.hallsymphony.model;

import com.hallsymphony.controller.HallController;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class Scheduler extends User {
    private HallController hallController;

    public Scheduler(String username, String password) {
        super(username, password, "Scheduler");
        hallController = new HallController();
    }

    @Override
    public void showDashboard() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Scheduler Dashboard");
            frame.setSize(800, 600);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            JTabbedPane tabbedPane = new JTabbedPane();

            // Hall Management Panel
            JPanel hallManagementPanel = new JPanel(new BorderLayout());
            List<Hall> halls = hallController.getAllHalls();
            String[] columnNames = {"Hall Name", "Capacity", "Price"};
            DefaultTableModel model = new DefaultTableModel(columnNames, 0);
            halls.forEach(h -> model.addRow(new Object[]{h.getHallName(), h.getCapacity(), h.getPrice()}));
            
            JTable hallTable = new JTable(model);
            hallManagementPanel.add(new JScrollPane(hallTable), BorderLayout.CENTER);

            JPanel buttonPanel = new JPanel();
            JButton addButton = new JButton("Add Hall");
            JButton editButton = new JButton("Edit Hall");
            JButton deleteButton = new JButton("Delete Hall");
            buttonPanel.add(addButton);
            buttonPanel.add(editButton);
            buttonPanel.add(deleteButton);
            hallManagementPanel.add(buttonPanel, BorderLayout.SOUTH);

            addButton.addActionListener(e -> {
                // Add hall functionality
                JTextField hallNameField = new JTextField();
                JTextField capacityField = new JTextField();
                JTextField priceField = new JTextField();
                Object[] message = {
                    "Hall Name:", hallNameField,
                    "Capacity:", capacityField,
                    "Price:", priceField
                };
                int option = JOptionPane.showConfirmDialog(frame, message, "Add New Hall", JOptionPane.OK_CANCEL_OPTION);
                if (option == JOptionPane.OK_OPTION) {
                    String name = hallNameField.getText();
                    int capacity = Integer.parseInt(capacityField.getText());
                    double price = Double.parseDouble(priceField.getText());
                    Hall newHall = new Hall(name, capacity, price);
                    hallController.addHall(newHall);
                    model.addRow(new Object[]{name, capacity, price});
                }
            });

            editButton.addActionListener(e -> {
                // Edit hall functionality
                int selectedRow = hallTable.getSelectedRow();
                if (selectedRow >= 0) {
                    String oldName = (String) model.getValueAt(selectedRow, 0);
                    int oldCapacity = (int) model.getValueAt(selectedRow, 1);
                    double oldPrice = (double) model.getValueAt(selectedRow, 2);
                    Hall oldHall = new Hall(oldName, oldCapacity, oldPrice);

                    JTextField hallNameField = new JTextField(oldName);
                    JTextField capacityField = new JTextField(String.valueOf(oldCapacity));
                    JTextField priceField = new JTextField(String.valueOf(oldPrice));
                    Object[] message = {
                        "Hall Name:", hallNameField,
                        "Capacity:", capacityField,
                        "Price:", priceField
                    };
                    int option = JOptionPane.showConfirmDialog(frame, message, "Edit Hall", JOptionPane.OK_CANCEL_OPTION);
                    if (option == JOptionPane.OK_OPTION) {
                        String newName = hallNameField.getText();
                        int newCapacity = Integer.parseInt(capacityField.getText());
                        double newPrice = Double.parseDouble(priceField.getText());
                        Hall newHall = new Hall(newName, newCapacity, newPrice);
                        hallController.updateHall(oldHall, newHall);
                        model.setValueAt(newName, selectedRow, 0);
                        model.setValueAt(newCapacity, selectedRow, 1);
                        model.setValueAt(newPrice, selectedRow, 2);
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "Please select a hall to edit.");
                }
            });

            deleteButton.addActionListener(e -> {
                // Delete hall functionality
                int selectedRow = hallTable.getSelectedRow();
                if (selectedRow >= 0) {
                    String name = (String) model.getValueAt(selectedRow, 0);
                    int capacity = (int) model.getValueAt(selectedRow, 1);
                    double price = (double) model.getValueAt(selectedRow, 2);
                    Hall hallToDelete = new Hall(name, capacity, price);
                    hallController.deleteHall(hallToDelete);
                    model.removeRow(selectedRow);
                } else {
                    JOptionPane.showMessageDialog(frame, "Please select a hall to delete.");
                }
            });

            tabbedPane.addTab("Hall Management", hallManagementPanel);
            frame.add(tabbedPane);
            frame.setVisible(true);
        });
    }
}