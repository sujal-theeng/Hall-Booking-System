package com.hallsymphony.controller;

import com.hallsymphony.model.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LoginController {
    private static final String USERS_FILE = "data/users.txt";

    public User login(String username, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3 && parts[0].equals(username) && parts[1].equals(password)) {
                    String userType = parts[2];
                    switch (userType) {
                        case "Administrator":
                            return new Administrator(username, password);
                        case "Manager":
                            return new Manager(username, password);
                        case "Scheduler":
                            return new Scheduler(username, password);
                        case "Customer":
                            return new Customer(username, password);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
}