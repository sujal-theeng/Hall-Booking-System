package com.hallsymphony.controller;

import com.hallsymphony.model.Booking;
import com.hallsymphony.model.Customer;
import com.hallsymphony.model.Hall;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BookingController {
    private static final String BOOKINGS_FILE = "data/bookings.txt";
    private final HallController hallController;

    public BookingController() {
        this.hallController = new HallController();
    }

    public List<Booking> getAllBookings() {
        List<Booking> bookings = new ArrayList<>();
        List<Hall> halls = hallController.getAllHalls();

        try (BufferedReader reader = new BufferedReader(new FileReader(BOOKINGS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    String bookingId = parts[0];
                    String customerUsername = parts[1];
                    String hallName = parts[2];
                    String dateString = parts[3];
                    String status = parts[4];

                    Customer customer = new Customer(customerUsername, ""); // Simplified for now
                    Hall hall = halls.stream().filter(h -> h.getHallName().equals(hallName)).findFirst().orElse(null);
                    
                    if (hall != null) {
                        try {
                            Date bookingDate = new SimpleDateFormat("yyyy-MM-dd").parse(dateString);
                            bookings.add(new Booking(bookingId, customer, hall, bookingDate, status));
                        } catch (ParseException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return bookings;
    }

    public void createBooking(Booking booking) {
        try (FileWriter fw = new FileWriter(BOOKINGS_FILE, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String dateString = sdf.format(booking.getBookingDate());
            String line = String.join(",",
                    booking.getBookingId(),
                    booking.getCustomer().getUsername(),
                    booking.getHall().getHallName(),
                    dateString,
                    booking.getStatus());
            out.println(line);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}