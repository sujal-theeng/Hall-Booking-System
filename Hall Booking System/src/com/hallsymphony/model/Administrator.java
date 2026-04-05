package com.hallsymphony.model;

import com.hallsymphony.controller.UserController;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class Administrator extends User {
    private UserController userController;

    public Administrator(String username, String password) {
        super(username, password, "Administrator");
        userController = new UserController();
    }

    @Override
    public void showDashboard() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Administrator Dashboard");
            frame.setSize(800, 600);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            JTabbedPane tabbedPane = new JTabbedPane();

            // User Management Panel
            JPanel userManagementPanel = new JPanel(new BorderLayout());
            List<User> users = userController.getAllUsers();
            String[] columnNames = {"Username", "User Type"};
            DefaultTableModel model = new DefaultTableModel(columnNames, 0);
            users.forEach(u -> model.addRow(new Object[]{u.getUsername(), u.getUserType()}));

            JTable userTable = new JTable(model);
            userManagementPanel.add(new JScrollPane(userTable), BorderLayout.CENTER);

            JPanel buttonPanel = new JPanel();
            JButton addUserButton = new JButton("Add User");
            JButton deleteUserButton = new JButton("Delete User");
            buttonPanel.add(addUserButton);
            buttonPanel.add(deleteUserButton);
            userManagementPanel.add(buttonPanel, BorderLayout.SOUTH);

            addUserButton.addActionListener(e -> {
                // Add user functionality
                JTextField usernameField = new JTextField();
                JTextField passwordField = new JPasswordField();
                JTextField userTypeField = new JTextField();
                Object[] message = {
                    "Username:", usernameField,
                    "Password:", passwordField,
                    "User Type:", userTypeField
                };
                int option = JOptionPane.showConfirmDialog(frame, message, "Add New User", JOptionPane.OK_CANCEL_OPTION);
                if (option == JOptionPane.OK_OPTION) {
                    String username = usernameField.getText();
                    String password = passwordField.getText();
                    String userType = userTypeField.getText();
                    User newUser = new User(username, password, userType) {
                        @Override
                        public void showDashboard() {
                            // No-op
                        }
                    };
                    userController.addUser(newUser);
                    model.addRow(new Object[]{username, userType});
                }
            });

            deleteUserButton.addActionListener(e -> {
                // Delete user functionality
                int selectedRow = userTable.getSelectedRow();
                if (selectedRow >= 0) {
                    String username = (String) model.getValueAt(selectedRow, 0);
                    User userToDelete = new User(username, "", "") {
                        @Override
                        public void showDashboard() {
                            // No-op
                        }
                    };
                    userController.deleteUser(userToDelete);
                    model.removeRow(selectedRow);
                } else {
                    JOptionPane.showMessageDialog(frame, "Please select a user to delete.");
                }
            });

            tabbedPane.addTab("User Management", userManagementPanel);
            frame.add(tabbedPane);
            frame.setVisible(true);
        });
    }
}