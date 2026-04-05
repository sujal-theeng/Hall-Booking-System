package com.hallsymphony.controller;

import com.hallsymphony.model.Hall;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class HallController {
    private static final String HALLS_FILE = "data/halls.txt";

    public List<Hall> getAllHalls() {
        List<Hall> halls = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(HALLS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String hallName = parts[0];
                    int capacity = Integer.parseInt(parts[1]);
                    double price = Double.parseDouble(parts[2]);
                    halls.add(new Hall(hallName, capacity, price));
                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
        return halls;
    }

    public void addHall(Hall hall) {
        try (FileWriter fw = new FileWriter(HALLS_FILE, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            String line = String.join(",", hall.getHallName(), String.valueOf(hall.getCapacity()), String.valueOf(hall.getPrice()));
            out.println(line);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void updateHall(Hall oldHall, Hall newHall) {
        List<Hall> halls = getAllHalls();
        try (FileWriter fw = new FileWriter(HALLS_FILE, false)) { // Overwrite the file
            for (Hall hall : halls) {
                if (hall.getHallName().equals(oldHall.getHallName())) {
                    addHall(newHall);
                } else {
                    addHall(hall);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void deleteHall(Hall hallToDelete) {
        List<Hall> halls = getAllHalls();
        halls.removeIf(hall -> hall.getHallName().equals(hallToDelete.getHallName()));
        try (FileWriter fw = new FileWriter(HALLS_FILE, false)) { // Overwrite the file
            for (Hall hall : halls) {
                addHall(hall);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}