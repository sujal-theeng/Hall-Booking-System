package com.hallsymphony.controller;

import com.hallsymphony.model.User;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class UserController {
    private static final String USERS_FILE = "data/users.txt";

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    // This is a simplified representation.
                    // In a real application, you would instantiate the correct User subclass.
                    users.add(new User(parts[0], parts[1], parts[2]) {
                        @Override
                        public void showDashboard() {
                            // No-op for this context
                        }
                    });
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }

    public void addUser(User user) {
        try (FileWriter fw = new FileWriter(USERS_FILE, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            String line = String.join(",", user.getUsername(), user.getPassword(), user.getUserType());
            out.println(line);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void deleteUser(User userToDelete) {
        List<User> users = getAllUsers();
        users.removeIf(user -> user.getUsername().equals(userToDelete.getUsername()));
        try (FileWriter fw = new FileWriter(USERS_FILE, false)) { // Overwrite the file
            for (User user : users) {
                addUser(user);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}